import { Component, CUSTOM_ELEMENTS_SCHEMA } from '@angular/core';
import { Router, RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { AppState } from '../store/ngrx.state';
import { Store } from '@ngrx/store';
import { isLoggedIn, selectCurrentUser } from '../store/ngrx.selectors';
import { CommonModule } from '@angular/common';
import { logout } from '../store/ngrx.actions';

@Component({
  selector: 'app-nav',
  standalone: true,
  imports: [RouterLink,RouterLinkActive,CommonModule],
  schemas : [CUSTOM_ELEMENTS_SCHEMA],
  templateUrl: './nav.component.html',
  styleUrl: './nav.component.scss'
})
export class NavComponent {
   currentUserLoggedIn: any = null;
   isLoggedIn: boolean = false;
   
  constructor(private store: Store<AppState>,
    private route:Router
  ) {
    this.store.select(selectCurrentUser).subscribe(user => {
      this.currentUserLoggedIn = user ? user.firstName : null;
    });
    this.store.select(isLoggedIn).subscribe(loggedIn => {
      this.isLoggedIn = loggedIn;
    });
  }

  logout(): void {
      localStorage.removeItem('authToken');
      this.store.dispatch(logout());
      this.route.navigate(['/login'])
  }
}
