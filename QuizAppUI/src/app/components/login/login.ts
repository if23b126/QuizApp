import {Component} from '@angular/core';
import {Router} from '@angular/router';
import {QuizAppService} from '../../services/quiz-app-service';
import {User} from '../../models/user';
import {AuthForm} from '../auth-form/auth-form';
import {AlertComponent} from 'ngx-bootstrap/alert';
import {AuthService} from '../../services/auth-service';

@Component({
  selector: 'app-login',
  templateUrl: './login.html',
  styleUrl: './login.css',
  imports: [
    AuthForm,
    AlertComponent
  ]
})
export class Login {

  protected loginError = false;
  protected errorMessage = '';

  constructor(
    private readonly router: Router,
    private readonly quizAppService: QuizAppService,
    private readonly authService: AuthService
  ) {
  }

  protected onLogin(user: User): void {
    this.quizAppService.login(user).subscribe({
      next: (res) => {
        this.authService.login(res.accessToken)
        this.router.navigate(['/home'], {
          state: {loginSuccess: true},
        });
      },
      error: (err) => {
        this.loginError = true;
        this.errorMessage = err.error.message;
      }
    });
  }

  protected onCancel(): void {
  }
}
