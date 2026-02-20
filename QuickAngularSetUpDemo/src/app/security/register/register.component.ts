import { Component, OnInit } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { UserDataServiceService } from '../../service/user-data-service.service';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { passwordMatchValidator } from '../../custom-validators/passwordMismatch.validator';
import { AppState } from '../../store/ngrx.state';
import { Store } from '@ngrx/store';
import { mapLoginResponseToAuthUser } from '../../models/auth.user.model';
import { setUser } from '../../store/ngrx.actions';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.scss']
})
export class RegisterComponent implements OnInit {
  registerForm: FormGroup;
  registerResponse: any;
  get f() {
    return this.registerForm.controls;
  }

  constructor(private fb: FormBuilder,
    private userService: UserDataServiceService,
    private router: Router,
    private store: Store<AppState>) {
    this.registerForm = this.fb.nonNullable.group({
      firstName: ['', Validators.required],
      lastName: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      confirmPassword: ['', [Validators.required, Validators.minLength(6)]]
    }, { validators: passwordMatchValidator });
  }

  ngOnInit(): void {
  }
  registerUser() {
    if (this.registerForm.invalid) {
      this.registerForm.markAllAsTouched();
      return;
    }

    this.userService.registerUser(this.registerForm.value).subscribe({
      next: (res) => {
        console.log('Registration successful:', res);
        this.registerResponse = res;
        this.registerForm.reset();
        localStorage.setItem('authToken', this.registerResponse.token);
        this.store.dispatch(setUser({ user: mapLoginResponseToAuthUser(this.registerResponse) }));
        this.router.navigate(['/']);
      },
      error: (err) => {
        console.log('Registration error:', err);
      }
    });
  }

}
