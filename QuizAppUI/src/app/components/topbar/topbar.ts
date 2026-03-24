import {Component, EventEmitter, Input, Output} from '@angular/core';
import {NgOptimizedImage} from '@angular/common';
import {RouterLink} from '@angular/router';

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
  }

  protected readonly localStorage = localStorage;
}
