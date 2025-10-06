import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { UsersService } from '../services/users.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-password-update',
  standalone: true,
  imports: [FormsModule,CommonModule],
  templateUrl: './password-update.component.html',
  styleUrl: './password-update.component.css'
})
export class PasswordUpdateComponent {

  passwordData = {
    oldPassword: '',
    newPassword: '',
    confirmPassword: ''
  };
  
  constructor(private userservices:UsersService,private router: Router){

  }
  errorMessage = '';

  onSubmit() {
    if (this.passwordData.newPassword !== this.passwordData.confirmPassword) {
      this.errorMessage = 'New password and confirmation do not match!';
      alert(this.errorMessage);
      return;
    }
    this.errorMessage = '';
    const use = this.userservices.getUser();
    var updateData = {
    newpassword: this.passwordData.newPassword,
    oldpassword: this.passwordData.oldPassword,
    username: use.username,
    userId: use.user_id
    }
    this.userservices.PassWordUpdate(updateData).subscribe((data:any)=>{
      console.log('Password updated:before sending',data);
      if(data.message==="Old Password Not Matched"){
        alert(JSON.stringify(data));
        this.router.navigate(['PasswordReset']);
      }
      else{
        alert(JSON.stringify(data)+"Please re login");
        this.router.navigate([''])
      }
      

    })

  }
}
