import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private readonly loggedInSubject = new BehaviorSubject<boolean>(this.hasToken());

  readonly loggedIn$ = this.loggedInSubject.asObservable();

  isLoggedIn(): boolean {
    return this.loggedInSubject.value;
  }

  setLoggedIn(value: boolean): void {
    this.loggedInSubject.next(value);
  }

  login(token: string): void {
    localStorage.setItem('token', token);
    this.setLoggedIn(true);
  }

  logout(): void {
    localStorage.removeItem('token');
    this.setLoggedIn(false);
  }

  private hasToken(): boolean {
    return localStorage.getItem('token') !== null;
  }
}
