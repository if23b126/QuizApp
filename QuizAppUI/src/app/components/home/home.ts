import {ChangeDetectorRef, Component, OnDestroy, OnInit} from '@angular/core';
import { RouterLink } from '@angular/router';
import {AlertComponent} from 'ngx-bootstrap/alert';
import {GameRequestBody} from '../../models/gameRequestBody';
import {QuizAppService} from '../../services/quiz-app-service';
import {AuthService} from '../../services/auth-service';
import {Subject, takeUntil} from 'rxjs';

@Component({
  selector: 'app-home',
  imports: [RouterLink, AlertComponent],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home implements OnInit, OnDestroy{
  private readonly destroy$ = new Subject<void>();

  constructor(
    private readonly quizAppService: QuizAppService,
    private readonly authService: AuthService,
    private readonly cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadQuizzes();

    this.authService.loggedIn$
      .pipe(takeUntil(this.destroy$))
      .subscribe(() => {
        this.loadQuizzes();
      });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  protected successMessage = history.state?.loginSuccess === true;
  protected signUpSuccess = history.state?.signUpSuccess === true;
  protected createQuizSuccess = history.state?.createQuizSuccess === true;
  protected quizzes: GameRequestBody[] = [];
  protected images: { [key: string]: string } = {};
  protected slugs: { [key: string]: string } = {};
  protected readonly localStorage = localStorage;

  private loadQuizzes(): void {
  this.quizzes = [];
  this.images = {};
  this.slugs = {};

  this.quizAppService.getQuizzes(true).subscribe(quizzes => {
    this.quizzes = [...quizzes];
    this.images = {};
    this.slugs = {};

    for (const quiz of this.quizzes) {
      for (const question of quiz.question) {
        if (question.image) {
          this.images[quiz.title] = question.image;
          this.slugs[quiz.title] = quiz.title.toLowerCase().replaceAll(' ', '-');
          break;
        }
      }
    }

    this.cdr.detectChanges();
  });
}
}
