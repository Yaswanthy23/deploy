import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, NgForm } from '@angular/forms';
import { UsersService } from '../services/users.service';

@Component({
  selector: 'app-registration',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './registration.component.html',
  styleUrls: ['./registration.component.css']
})
export class RegistrationComponent {

  roles = [
    { id: 1, name: 'Admin' },
    { id: 3, name: 'Customer' },
    { id: 2, name: 'Manager' }
  ];

  user = {
    username: '',
    password: '',
    firstname: '',
    lastname: '',
    email: '',
    phone: '',
    roleId: 0
  };

  constructor(private userService :UsersService ){

  }
  onSubmit(form: NgForm) {
    if (form.valid) {
      console.log("role Id", this.user);
      this.SubmitToDatabase(this.user);
      form.resetForm();
    } else {
      alert("Please fill all required fields!");
    }
  }
  SubmitToDatabase(userData:any){
    const user = this.userService.getUser();
    var users = {
      username : userData.username,
      password:userData.password,
      firstname:userData.firstname,
      lastname:userData.lastname,
      email:userData.email,
      phone:userData.phone,
      role_id:userData.roleId,
      modified_by:user.username,
      useridwhomodify:user.user_id
    }
    this.userService.UserRegestrationBYadmin(users).subscribe((Data:any)=>{
      var message = Data.message
      alert(message)
    })
  }
}
