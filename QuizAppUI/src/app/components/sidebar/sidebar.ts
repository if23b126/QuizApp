import {Component, EventEmitter, Input, Output} from '@angular/core';
import { RouterLink } from '@angular/router';
import {CollapseDirective} from 'ngx-bootstrap/collapse';

@Component({
  selector: 'app-sidebar',
  imports: [
    RouterLink,
    CollapseDirective
  ],
  templateUrl: './sidebar.html',
  styleUrl: './sidebar.css',
})
export class Sidebar {
  @Input() isMenuCollapsed = true;
  @Output() isMenuCollapsedChange = new EventEmitter<void>();

  protected toggleMenu(): void {
    this.isMenuCollapsedChange.emit();
  }

  protected readonly localStorage = localStorage;
}
