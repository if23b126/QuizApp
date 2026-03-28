import {Component, OnInit} from '@angular/core';
import { RouterLink } from '@angular/router';
import {AlertComponent} from 'ngx-bootstrap/alert';
import {GameRequestBody} from '../../models/gameRequestBody';
import {QuizAppService} from '../../services/quiz-app-service';

@Component({
  selector: 'app-home',
  imports: [RouterLink, AlertComponent],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home implements OnInit{

  constructor(private readonly quizAppService: QuizAppService) {
  }

  ngOnInit(): void {
    this.loadQuizzes();
  }

  protected successMessage = history.state?.loginSuccess === true;
  protected signUpSuccess = history.state?.signUpSuccess === true;
  protected createQuizSuccess = history.state?.createQuizSuccess === true;
  protected quizzes: GameRequestBody[] = [];
  protected images: { [key: string]: string } = {};
  protected slugs: { [key: string]: string } = {};
  protected readonly localStorage = localStorage;

  private loadQuizzes() {
    this.quizAppService.getQuizzes().subscribe(quizzes => {
      this.quizzes = quizzes;
      this.images = {};

      for (const quiz of this.quizzes) {
        for (const question of quiz.question) {
          if (question.image) {
            this.images[quiz.title] = question.image;
            this.slugs[quiz.title] = quiz.title.toLowerCase().replace(/ /g, '-');
            break;
          }
        }
      }
    });
  }
}
