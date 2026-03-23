import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import {AlertComponent} from 'ngx-bootstrap/alert';
import {User} from '../../models/user';
import {UserPipe} from '../../pipes/user-pipe-pipe';

export type AuthFormMode = 'login' | 'signup';

@Component({
  selector: 'app-auth-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, AlertComponent],
  templateUrl: './auth-form.html',
  styleUrl: './auth-form.css',
})
export class AuthForm {
  private readonly userPipe = new UserPipe();
  private readonly fb = inject(FormBuilder);

  protected errorMessage = '';
  protected submittedAttempt = false;

  private readonly passwordPattern = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[^A-Za-z\d]).{8,}$/;

  @Input() mode: AuthFormMode = 'login';
  @Output() submitted = new EventEmitter<User>();
  @Output() cancelled = new EventEmitter<void>();

  showPassword = false;

  form = this.fb.nonNullable.group({
    username: ['', [Validators.required]],
    password: ['', [Validators.required, Validators.pattern(this.passwordPattern)]],
  });

  togglePassword(): void {
    this.showPassword = !this.showPassword;
  }

  cancel(): void {
    this.cancelled.emit();
  }

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      this.submittedAttempt = true;
      this.errorMessage = 'Please fix the highlighted fields.';
      return;
    }

    this.submitted.emit(this.userPipe.transform(this.form.getRawValue()));
  }

  hasError(controlName: 'username' | 'password', errorName: string): boolean {
    const control = this.form.get(controlName);
    return !!control && control.hasError(errorName) && (control.touched || this.submittedAttempt);
  }

  get passwordRequirements(): string {
    return 'Password must be at least 8 characters and include uppercase, lowercase, number, and special character.';
  }

  get submitLabel(): string {
    return this.mode === 'login' ? 'Login' : 'Sign up';
  }
}
