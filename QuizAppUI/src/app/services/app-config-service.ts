import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { firstValueFrom } from 'rxjs';
import { AppConfig } from '../models/appConfig';

@Injectable({ providedIn: 'root' })
export class AppConfigService {
  private config!: AppConfig;

  constructor(private readonly http: HttpClient) {}

  load(): Promise<void> {
    return firstValueFrom(this.http.get<AppConfig>('assets/config.json'))
      .then((cfg) => {
        this.config = cfg;
      });
  }

  get apiUrl(): string {
    return this.config.apiUrl;
  }

  get websocketUrl(): string {
    return this.config.websocketUrl;
  }
}
