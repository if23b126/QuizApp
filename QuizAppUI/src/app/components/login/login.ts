import {Component} from '@angular/core';
import {Router} from '@angular/router';
import {QuizAppService} from '../../services/quiz-app-service';
import {User} from '../../models/user';
import {AuthForm} from '../auth-form/auth-form';

@Component({
  selector: 'app-login',
  templateUrl: './login.html',
  styleUrl: './login.css',
  imports: [
    AuthForm
  ]
})
export class Login {
  constructor(
    private readonly router: Router,
    private readonly quizAppService: QuizAppService
  ) {
  }

  protected onLogin(user: User): void {
    this.quizAppService.login(user).subscribe({
      next: (res) => {
        localStorage.setItem('token', res.accessToken);
        this.router.navigate(['/home'], {
          state: {loginSuccess: true},
        });
      },
      error: (err) => {
        console.error(err);
      }
    });
  }

  protected onCancel(): void {
  }
}
