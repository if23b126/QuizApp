import {Component, EventEmitter, inject, Input, Output} from '@angular/core';
import {NgOptimizedImage} from '@angular/common';
import {Router, RouterLink} from '@angular/router';
import {Home} from '../home/home';
import {AuthService} from '../../services/auth-service';
import {QuizAppService} from '../../services/quiz-app-service';

@Component({
  selector: 'app-topbar',
  imports: [
    NgOptimizedImage,
    RouterLink
  ],
  templateUrl: './topbar.html',
  styleUrl: './topbar.css',
})
export class Topbar {

  constructor(
    private readonly router: Router,
    private readonly quizAppService: QuizAppService,
    private readonly authService: AuthService
  ) {}

  @Input() title = '';
  @Input() isMenuCollapsed = true;

  @Output() isMenuCollapsedChange = new EventEmitter<void>();
  @Output() collapseMenuChange = new EventEmitter<void>();

  protected toggleMenu(): void {
    this.isMenuCollapsedChange.emit();
  }

  protected collapseMenu(): void {
    if (window.innerWidth < 992) {
      this.collapseMenuChange.emit();
    }
  }

  protected logout(): void {
    this.authService.logout();
    this.quizAppService.clearQuizzesCache();
    this.collapseMenu();
    this.router.navigateByUrl('/home');
  }

  protected readonly localStorage = localStorage;
}
