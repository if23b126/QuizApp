import {Component, HostListener, OnInit, signal} from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {Sidebar} from './components/sidebar/sidebar';
import {Topbar} from './components/topbar/topbar';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Sidebar, Topbar],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {protected readonly title = signal('QuizApp');
  protected isMenuCollapsed = true;
  protected isMobileView = false;

  ngOnInit(): void {
    this.updateLayoutState();
  }

  @HostListener('window:resize')
  onWindowResize(): void {
    this.updateLayoutState();
  }

  protected toggleMenu(): void {
    if (!this.isMobileView) {
      return;
    }

    this.isMenuCollapsed = !this.isMenuCollapsed;
  }

  protected collapseMenu(): void {
    this.isMenuCollapsed = true;
  }

  private updateLayoutState(): void {
    this.isMobileView = window.innerWidth < 992;
    this.isMenuCollapsed = this.isMobileView;
  }
}
