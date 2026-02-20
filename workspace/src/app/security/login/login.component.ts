import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { UserDataServiceService } from '../../service/user-data-service.service';
import { AppState } from '../../store/ngrx.state';
import { Store } from '@ngrx/store';
import { setUser } from '../../store/ngrx.actions';
import { mapLoginResponseToAuthUser } from '../../models/auth.user.model';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule,RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.scss'
})
export class LoginComponent {
  loginForm: FormGroup;
  loading = false;
  errorMessage: string | null = null;
  loginResponse: any;

  constructor(private fb: FormBuilder, 
    private authService: UserDataServiceService,
    private store: Store<AppState>,
    private router: Router
  ) {
    this.loginForm = this.fb.group({
      email: ['', [Validators.required]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

  onSubmit(): void {
    if (this.loginForm.invalid) { this.loginForm.markAllAsTouched(); return; };

    this.loading = true;
    this.errorMessage = null;
    const loginPayload = {
      email: this.loginForm.value.email,
      password: this.loginForm.value.password
    }
    this.authService.loginUser(loginPayload).subscribe({
      next: (res) => {
        this.loading = false;
        console.log('Login successful:', res);
        this.loginResponse = res;
        localStorage.setItem('authToken', this.loginResponse.token);
        this.store.dispatch(setUser({ user:  mapLoginResponseToAuthUser(this.loginResponse)}));
        this.loginForm.reset();
        this.router.navigate(['/']);
      },
      error: (err) => {
        this.loading = false;
        console.log('Login error:', err);
        this.errorMessage = err.error.message || 'Login failed. Please try again.';
      }
    });
  }

}
