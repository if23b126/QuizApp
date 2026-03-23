import { Component } from '@angular/core';
import {AuthForm, AuthFormValue} from "../auth-form/auth-form";
import {Router} from '@angular/router';

@Component({
  selector: 'app-sign-up',
    imports: [
        AuthForm
    ],
  templateUrl: './sign-up.html',
  styleUrl: './sign-up.css',
})
export class SignUp {
  protected readonly title = 'Sign Up';

  constructor(private readonly router: Router) { }

  protected onSignUp($event: AuthFormValue): void {
    this.router.navigate(['/home'], {
      state: { signUpSuccess: true }
    });

    console.log($event);
  }

  protected onCancel(): void {}
}
