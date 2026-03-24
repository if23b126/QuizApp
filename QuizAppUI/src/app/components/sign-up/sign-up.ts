import { Component } from '@angular/core';
import {AuthForm} from "../auth-form/auth-form";
import {Router} from '@angular/router';
import {User} from '../../models/user';
import {QuizAppService} from '../../services/quiz-app-service';
import {AlertComponent} from 'ngx-bootstrap/alert';

@Component({
  selector: 'app-sign-up',
  imports: [
    AuthForm,
    AlertComponent
  ],
  templateUrl: './sign-up.html',
  styleUrl: './sign-up.css',
})
export class SignUp {

  protected signUpError = false;
  protected errorMessage = '';

  constructor(
    private readonly router: Router,
    private readonly quizAppService: QuizAppService
  ) { }

  protected onSignUp(user: User): void {
    this.quizAppService.signUp(user).subscribe({
      next: (res) => {
        if (res.status !== 201) {
          this.signUpError = true;
          this.errorMessage = res.message;
          return;
        }

        this.quizAppService.login(user).subscribe({
          next: (res) => {
            localStorage.setItem('token', res.accessToken);
            this.router.navigate(['/home'], {
              state: {signUpSuccess: true},
            });
          },
          error: (err) => {
            this.signUpError = true;
            this.errorMessage = err.message;
          }
        });
      },
      error: (err) => {
        this.signUpError = true;
        this.errorMessage = err.error.message;
      }
    });
  }

  protected onCancel(): void {}
}
