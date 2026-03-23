import {Component} from '@angular/core';
import {AuthForm, AuthFormValue} from '../auth-form/auth-form';
import {Router} from '@angular/router';

@Component({
  selector: 'app-login',
  imports: [
    AuthForm
  ],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  protected readonly title = 'Login';

  constructor(private readonly router: Router) { }

  protected onLogin($event: AuthFormValue): void {
    this.router.navigate(['/home'], {
      state: {loginSuccess: true}
    });

    console.log($event);
  }

  protected onCancel(): void {}
}
