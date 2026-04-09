import { Routes } from '@angular/router';
import {Home} from './components/home/home';
import {Login} from './components/login/login';
import {SignUp} from './components/sign-up/sign-up';
import {CreateQuiz} from './components/create-quiz/create-quiz';
import {Quiz} from './components/quiz/quiz';
import {JoinGame} from './components/join-game/join-game';
import {GamePlay} from './components/game-play/game-play';

export const routes: Routes = [
  { path: '', redirectTo: '/home', pathMatch: 'full' },
  { path: 'home', component: Home },
  { path: 'login', component: Login },
  { path: 'sign-up', component: SignUp},
  { path: 'create-quiz', component: CreateQuiz},
  { path: 'quiz/:slug', component: Quiz},
  { path: 'join-game', component: JoinGame},
  { path: 'game-play', component: GamePlay }
];
