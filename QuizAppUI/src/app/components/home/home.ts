import { Component } from '@angular/core';
import {AlertComponent} from 'ngx-bootstrap/alert';

@Component({
  selector: 'app-home',
  imports: [
    AlertComponent
  ],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home {
  protected successMessage = history.state?.loginSuccess === true;
  protected signUpSuccess = history.state?.signUpSuccess === true;
  protected createQuizSuccess = history.state?.createQuizSuccess === true;
}
