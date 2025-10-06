import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { Router } from '@angular/router';
import { User } from '../interfaces/User';
import { UsersService } from '../services/users.service';


@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  loginData = {
    username: '',
    password: '',
    role_name: ''
  };
  message='';

  constructor(private router: Router,private userservices:UsersService) {}

  onSubmit(form: NgForm) {
  if (form.valid) {
    console.log('Login Data:', this.loginData);
   
    this.addTodatabase(this.loginData);
  }
}

addTodatabase(user: User) {
  this.userservices.Login(user).subscribe({
    next: (data: any) => {
      console.log('login response', data);


      this.message = data.message;

      if (data.flag === 1) {
      
        this.userservices.fetchingUserDetails(data.userId).subscribe((userData: any) => {
          console.log('after login userdata', data);
          this.userservices.savingUserDetailsAfterLogin(userData);

          switch (data.role?.toUpperCase()) {
            case 'ADMIN':
              
              this.router.navigate(['/adminDashboard']);
              break;
            case 'EMPLOYEE':
              this.router.navigate(['/ManagerDashboard']);
              break;
            case 'CUSTOMER':
              this.router.navigate(['/CustomerDashboard']);
              break;
            default:
              this.router.navigate(['']);
              break;
          }
        });
      } else {
        this.message = data.message || 'Invalid credentials';
      }
    },
    error: (err) => {
      console.error('Login error', err);
      this.message = 'Something went wrong. Please try again.';
    }
  });
}
}