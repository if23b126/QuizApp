import {Component, inject} from '@angular/core';
import {CommonModule, NgOptimizedImage} from '@angular/common';
import {ReactiveFormsModule, FormArray, FormBuilder, Validators} from '@angular/forms';
import {Router} from '@angular/router';
import {QuestionRequestBody} from '../../models/quesitonRequestBody';
import {GameRequestBody} from '../../models/gameRequestBody';
import {QuizAppService} from '../../services/quiz-app-service';
import {AlertComponent} from 'ngx-bootstrap/alert';
import {Answer} from '../../models/answer';

@Component({
  selector: 'app-create-quiz',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, NgOptimizedImage, AlertComponent],
  templateUrl: './create-quiz.html',
  styleUrl: './create-quiz.css',
})
export class CreateQuiz {

  protected loginError = false;
  protected errorMessage = '';

  constructor(
      private readonly router: Router,
      private readonly quizAppService: QuizAppService
    ) {
  }

  private readonly fb = inject(FormBuilder);
  protected readonly form = this.fb.group({
    title: ['', [Validators.required, Validators.minLength(3)]],
    publicGame: [false],
    question: this.fb.array([this.createQuestionGroup()]),
    image: ['']
  });

  protected imagePreviews: string[] = [];

  protected get questions(): FormArray {
    return this.form.get('question') as FormArray;
  }

  protected addQuestion(): void {
    this.questions.push(this.createQuestionGroup());
    this.imagePreviews.push('');
  }

  protected removeQuestion(index: number): void {
    if (this.questions.length === 1) {
      this.questions.at(0).reset();
      this.imagePreviews[0] = '';
      return;
    }

    this.questions.removeAt(index);
    this.imagePreviews.splice(index, 1);
  }

  protected onImageSelected(event: Event, index: number): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];

    if (!file) {
      return;
    }

    const reader = new FileReader();
    reader.onload = () => {
      const base64 = String(reader.result ?? '');
      this.imagePreviews[index] = base64;
      this.questions.at(index).get('image')?.setValue(base64);
    };
    reader.readAsDataURL(file);
  }

  protected cancel(): void {
    this.router.navigate(['/home']);
  }

  protected saveQuiz(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const quizData = this.form.getRawValue();
    let request: GameRequestBody = {
      title: <string>quizData.title,
      publicGame: <boolean>quizData.publicGame,
      question: <QuestionRequestBody[]>quizData.question.map((question) => {
        return {
          question: <string>question.question,
          correctAnswer: <Answer>{ answer: question.correctAnswer, isCorrect: true },
          wrongAnswer1: <Answer>{ answer: question.wrongAnswer1, isCorrect: false },
          wrongAnswer2: <Answer>{ answer: question.wrongAnswer2, isCorrect: false },
          wrongAnswer3: <Answer>{ answer: question.wrongAnswer3, isCorrect: false },
          image: <string>question.image,
        };
      })
    }

    this.quizAppService.createQuiz(request).subscribe({
      next: () => {
        this.router.navigate(['/home'], {
          state: {createQuizSuccess: true},
        });
      },
      error: (err) => {
        this.loginError = true;
        this.errorMessage = err.error.message;
      }
    });
  }

  private createQuestionGroup() {
    return this.fb.group({
      question: ['', Validators.required],
      correctAnswer: ['', Validators.required],
      wrongAnswer1: ['', Validators.required],
      wrongAnswer2: ['', Validators.required],
      wrongAnswer3: ['', Validators.required],
      image: ['']
    });
  }
}
