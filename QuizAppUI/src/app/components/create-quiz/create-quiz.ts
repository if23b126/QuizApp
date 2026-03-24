import {Component, inject} from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormArray, FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'app-create-quiz',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './create-quiz.html',
  styleUrl: './create-quiz.css',
})
export class CreateQuiz {
  private readonly fb = inject(FormBuilder);
  protected readonly form = this.fb.group({
    title: ['', [Validators.required, Validators.minLength(3)]],
    questions: this.fb.array([this.createQuestionGroup()]),
  });

  protected imagePreviews: string[] = [];

  protected get questions(): FormArray {
    return this.form.get('questions') as FormArray;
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
      this.imagePreviews[index] = String(reader.result ?? '');
    };
    reader.readAsDataURL(file);
  }

  protected saveQuiz(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const quizData = this.form.value;
    console.log('Quiz payload:', quizData);
  }

  private createQuestionGroup() {
    return this.fb.group({
      question: ['', Validators.required],
      correctAnswer: ['', Validators.required],
      wrongAnswer1: ['', Validators.required],
      wrongAnswer2: ['', Validators.required],
      wrongAnswer3: ['', Validators.required],
      image: [null],
    });
  }
}
