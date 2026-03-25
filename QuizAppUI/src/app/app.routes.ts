import { Routes } from '@angular/router';
import {Home} from './components/home/home';
import {Login} from './components/login/login';
import {SignUp} from './components/sign-up/sign-up';
import {CreateQuiz} from './components/create-quiz/create-quiz';

export const routes: Routes = [
  { path: '', redirectTo: '/home', pathMatch: 'full' },
  { path: 'home', component: Home },
  { path: 'login', component: Login },
  { path: 'sign-up', component: SignUp},
  { path: 'create-quiz', component: CreateQuiz},
];
