import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, shareReplay } from 'rxjs';
import { AppConfigService } from './app-config-service';
import { GameRequestBody } from '../models/gameRequestBody';
import { JwtResponse } from '../models/jwtResponse';
import { Response } from '../models/response';
import { User } from '../models/user';

@Injectable({
  providedIn: 'root',
})
export class QuizAppService {
  private readonly http = inject(HttpClient);
  private readonly config = inject(AppConfigService);

  private quizzesCache$?: Observable<GameRequestBody[]>;
  private quizzesCacheTime = 0;
  private readonly quizzesCacheTtlMs = 5000; // 5 minutes

  public login(user: User): Observable<JwtResponse> {
    return this.http.post<JwtResponse>(`${this.config.apiUrl}/user/login`, user);
  }

  public signUp(user: User): Observable<Response> {
    return this.http.post<Response>(`${this.config.apiUrl}/user`, user);
  }

  public createQuiz(game: GameRequestBody): Observable<Response> {
    this.clearQuizzesCache();
    return this.http.post<Response>(`${this.config.apiUrl}/game`, game);
  }

  public getQuizzes(forceRefresh = false): Observable<GameRequestBody[]> {
    const cacheExpired = Date.now() - this.quizzesCacheTime > this.quizzesCacheTtlMs;

    if (forceRefresh || !this.quizzesCache$ || cacheExpired) {
      this.quizzesCacheTime = Date.now();
      this.quizzesCache$ = this.http
        .get<GameRequestBody[]>(`${this.config.apiUrl}/game`)
        .pipe(shareReplay(1));
    }

    return this.quizzesCache$;
  }

  public clearQuizzesCache(): void {
    this.quizzesCache$ = undefined;
    this.quizzesCacheTime = 0;
  }
}
