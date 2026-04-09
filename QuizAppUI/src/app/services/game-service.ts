import {inject, Injectable} from '@angular/core';
import {AppConfigService} from './app-config-service';

@Injectable({
  providedIn: 'root',
})
export class GameService {
  private websocket!: WebSocket;
  private readonly config = inject(AppConfigService);

  constructor() {}

  connect(gameId: number, user: string): WebSocket {

    this.websocket = new WebSocket(`${this.config.websocketUrl}/websocket/${gameId}/${user}`);

    this.websocket.onopen = () => {
      console.log('Connected to WebSocket server');
    };

    this.websocket.onclose = () => {
      console.log('WebSocket connection closed');
    };

    return this.websocket;
  }

  disconnect(): void {
    if (this.websocket) {
      this.websocket.close();
    }
  }
}
