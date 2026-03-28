import {Component, EventEmitter, inject, Input, Output} from '@angular/core';
import {NgOptimizedImage} from '@angular/common';
import {Router, RouterLink} from '@angular/router';
import {Home} from '../home/home';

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

  constructor(private readonly router: Router) {
  }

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
    localStorage.removeItem('token');
    this.collapseMenu();
    this.router.navigate(['/home']);
  }

  protected readonly localStorage = localStorage;
}
