import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { AdminNavBarComponent } from '../admin-nav-bar/admin-nav-bar.component';
import { UsersService } from '../services/users.service';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-admin-profile',
  standalone: true,
  imports: [FormsModule,CommonModule,AdminNavBarComponent,RouterModule ],
  templateUrl: './admin-profile.component.html',
  styleUrl: './admin-profile.component.css'
})
export class AdminProfileComponent {
  isEditMode = false;
  user = {
    user_id: '',
    username: '',
    firstname: '',
    lastname: '',
    email: '',
    phone: '',
    role_id: 0
  };
  
  constructor(private userservices:UsersService, private router:Router){
    const users = this.userservices.getUser();
    this.user = {
      user_id:users.user_id,
      username:users.username,
      firstname:users.firstname,
      lastname:users.lastname,
      email:users.email,
      phone:users.phone,
      role_id: 1
      };

  }

 

  toggleEdit() {
    const users = this.userservices.getUser();
    this.user = {
      user_id:users.user_id,
      username:users.username,
      firstname:users.firstname,
      lastname:users.lastname,
      email:users.email,
      phone:users.phone,
      role_id: 1
      };
    this.isEditMode = !this.isEditMode;
   }

  saveProfile() {
    console.log('Saving profile...', this.user);
   
    this.saveToBackend(this.user);
   
  }

  cancelEdit() {
    this.isEditMode = false;
   
  }
  saveToBackend(details:any){
    const user = this.userservices.getUser();
    var users = {
      firstname:details.firstname,
      lastname:details.lastname,
      email:details.email,
      phone:details.phone,
      userid:details.user_id,
      modified_by:user.username
    }
    this.userservices.editingUsersAfterLogin(users).subscribe((Data:any)=>{
      if(Data.message==="Updated succesfully"){
        this.userservices.savingUserDetailsAfterLogin(details);

        this.isEditMode=false;
        alert(Data.message);
        this.router.navigate(['/profile'])
      }
      else{
        alert("Updation failed")
      }
    })

  }
  PasswordReset(){
    this.router.navigate(['/PasswordReset'])
  }
}