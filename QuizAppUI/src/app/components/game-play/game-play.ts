import {ChangeDetectorRef, Component, Input, OnDestroy, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { QuestionRequestBody } from '../../models/quesitonRequestBody';
import {GameService} from '../../services/game-service';

@Component({
  selector: 'app-game-play',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './game-play.html',
  styleUrl: './game-play.css',
})
export class GamePlay implements OnInit, OnDestroy {
  protected readonly gameCode: number = history.state?.gameCode;
  protected readonly gameHost: boolean = history.state?.gameHost;
  protected readonly gameId: string = history.state?.gameId;
  protected readonly user: string = history.state?.user;
  protected websocket: WebSocket | null = null;
  protected question: QuestionRequestBody | null = null;
  protected answerResult: boolean | null = null;
  protected isAnswered: boolean = false;
  protected showNextButton: boolean = false;

  constructor(
    private readonly gameService: GameService,
    private readonly cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.websocket = this.gameService.connect(this.gameCode, this.user);
    this.websocket.onmessage = (event) => {
      const data = event.data;
      console.log('Received WebSocket message:', data);
      if (data === 'true' || data === 'false') {
        setTimeout(() => {
          this.answerResult = data === 'true';
          this.cdr.detectChanges();
        }, 10000);
      } else {
        try {
          this.question = JSON.parse(data);
          console.log('Parsed question:', this.question);
          this.answerResult = null;
          this.isAnswered = false;
          this.showNextButton = this.gameHost;
        } catch (e) {
          console.error('Error parsing WebSocket message:', e, data);
        }
      }
      this.cdr.detectChanges();
    };
  }

  startGame(): void {
    if (this.websocket) {
      this.websocket.send('START;' + this.gameId);
    }
  }

  submitAnswer(answerId: string | null): void {
    if (this.gameHost) {
      return;
    }
    if (this.websocket && answerId && !this.isAnswered) {
      this.isAnswered = true;
      this.websocket.send(JSON.stringify({ answerID: answerId }));
    }
  }

  ngOnDestroy(): void {
    this.gameService.disconnect();
  }
}
