import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth-service';

@Component({
  selector: 'app-join-game',
  imports: [CommonModule, FormsModule],
  templateUrl: './join-game.html',
  styleUrl: './join-game.css',
})
export class JoinGame {
  gameCode = '';
  gameUsername = '';

  constructor(public authService: AuthService) {}

  get isLoggedIn(): boolean {
    return this.authService.isLoggedIn();
  }

  joinGame(): void {
    // TODO: send gameCode + optional gameUsername to backend
    console.log({
      gameCode: this.gameCode,
      gameUsername: this.isLoggedIn ? undefined : this.gameUsername,
    });
  }
}
