import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth-service';
import {Router} from '@angular/router';

@Component({
  selector: 'app-join-game',
  imports: [CommonModule, FormsModule],
  templateUrl: './join-game.html',
  styleUrl: './join-game.css',
})
export class JoinGame {
  gameCode = '';
  gameUsername = '';

  constructor(
    public authService: AuthService,
    private readonly router: Router) {}

  get isLoggedIn(): boolean {
    return this.authService.isLoggedIn();
  }

  joinGame(): void {
    this.router.navigateByUrl('/game-play',
      {
        state: {
          gameCode: this.gameCode,
          gameHost: false,
          gameId: undefined,
          user: this.gameUsername === '' ? 'guest' : this.gameUsername
        }
      }).then(() => console.log('Navigation completed'));
  }
}
