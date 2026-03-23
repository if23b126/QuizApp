import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../models/user';
import { JwtResponse } from '../models/jwtResponse';
import { AppConfigService } from './app-config-service';

@Injectable({
  providedIn: 'root',
})
export class QuizAppService {
  private readonly http = inject(HttpClient);
  private readonly config = inject(AppConfigService);

  public login(user: User): Observable<JwtResponse> {
    return this.http.post<JwtResponse>(`${this.config.apiUrl}/user/login`, user);
  }
}
