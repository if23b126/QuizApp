import {ChangeDetectorRef, Component, inject, OnInit} from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { QuizAppService } from '../../services/quiz-app-service';
import { GameRequestBody } from '../../models/gameRequestBody';

@Component({
  selector: 'app-quiz',
  imports: [],
  templateUrl: './quiz.html',
  styleUrl: './quiz.css',
})
export class Quiz implements OnInit {
  private readonly route = inject(ActivatedRoute);

  protected readonly quizSlug = this.route.snapshot.paramMap.get('slug') ?? 'quiz';
  protected quiz: GameRequestBody | undefined = undefined;
  protected notFound = false;

  constructor(
    private readonly quizAppService: QuizAppService,
    private readonly router: Router,
    private readonly cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadQuiz();
  }

  protected goBack(): void {
    this.router.navigate(['/home']);
  }

  protected startHosting(): void {
    this.router.navigateByUrl('/game-play',
      {
        state: {
          gameCode: Math.floor(Math.random() * 10000) + 1,
          gameHost: true,
          gameId: this.quiz?.gameId,
          user: 'host'
        }
      }).then(() => console.log('Navigation completed'));

    if (!this.quiz) {
      return;
    }

    // navigate or call hosting logic here
    console.log('Hosting quiz:', this.quiz.title);
  }

  private loadQuiz(): void {
    this.quizAppService.getQuizzes().subscribe((quizzes) => {
      this.quiz = quizzes.find(
        q => q.title.toLowerCase().replaceAll(' ', '-') === this.quizSlug
      );

      this.notFound = !this.quiz;

      this.cdr.detectChanges();
    });
  }
}
