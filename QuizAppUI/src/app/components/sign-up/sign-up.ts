import { Component } from '@angular/core';
import {AuthForm} from "../auth-form/auth-form";
import {Router} from '@angular/router';
import {User} from '../../models/user';

@Component({
  selector: 'app-sign-up',
    imports: [
        AuthForm
    ],
  templateUrl: './sign-up.html',
  styleUrl: './sign-up.css',
})
export class SignUp {

  constructor(private readonly router: Router) { }

  protected onSignUp($event: User): void {
    this.router.navigate(['/home'], {
      state: { signUpSuccess: true }
    });

    console.log($event);
  }

  protected onCancel(): void {}
}
