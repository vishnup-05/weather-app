import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent {
  user = {
    username: '',
    password: ''
  };
  successMessage: string = '';
  errorMessage: string = '';

  constructor(private authService: AuthService, private router: Router) { }

  register(): void {
    this.authService.register(this.user).subscribe(
      response => {
        this.successMessage = 'Registration successful! You can now log in.';
        this.errorMessage = '';
        // Optionally navigate to login page after successful registration
        // this.router.navigate(['/login']);
      },
      error => {
        this.errorMessage = error.error || 'Registration failed. Please try again.';
        this.successMessage = '';
        console.error('Registration error:', error);
      }
    );
  }
}