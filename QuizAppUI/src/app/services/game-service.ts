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
    let wsUrl = this.config.websocketUrl;
    if (!wsUrl) {
      // If websocketUrl is empty, use the current host and protocol
      const protocol = window.location.protocol === 'https:' ? 'wss:' : 'ws:';
      const host = window.location.host;
      wsUrl = `${protocol}//${host}/websocket`;
    }

    const fullUrl = `${wsUrl}/${gameId}/${user}`.replace(/([^:])\/\//g, '$1/');
    this.websocket = new WebSocket(fullUrl);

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
