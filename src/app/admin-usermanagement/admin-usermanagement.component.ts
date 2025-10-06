import { Component, OnInit } from '@angular/core';
import { AdminNavBarComponent } from '../admin-nav-bar/admin-nav-bar.component';
import { AdminManagementView } from '../interfaces/AdminManagementView';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { UsersService } from '../services/users.service';

@Component({
  selector: 'app-admin-usermanagement',
  standalone: true,
  imports: [AdminNavBarComponent,CommonModule,FormsModule ],
  templateUrl: './admin-usermanagement.component.html',
  styleUrl: './admin-usermanagement.component.css'
})
export class AdminUsermanagementComponent implements OnInit  {
  users: AdminManagementView[] = [];
  filteredUsers: AdminManagementView[] = [];
  paginatedUsers: AdminManagementView[] = [];

  searchTerm: string = '';

  constructor(private router: Router,private userservices:UsersService) {}


  ngOnInit(): void {
    this.userservices.fetchAllUsers().subscribe((user:any)=>{
      this.users=user;
      console.log(this.users);
    
     this.paginatedUsers=user;
     })
  }

  ngOnChanges(){
    this.filterUsers();
  }

  

  filterUsers() {
    const term = this.searchTerm.toLowerCase();

    this.filteredUsers = this.users.filter(user =>
      user.user_id?.toString().includes(term) ||
      user.username?.toLowerCase().includes(term) ||
      user.email?.toLowerCase().includes(term)
    );
    this.paginatedUsers = this.filteredUsers;
  }

  addusers() {
    this.router.navigate(['/UserRegistration'])
  }
  selectedUser: any = null;

  modifyUser(user: any) {
    console.log('Modify user:', user);
    this.selectedUser = { ...user };
  }

  cancelEdit() {
    this.selectedUser = null;
  }

  submitEdit() {
    const user = this.userservices.getUser();
    console.log('Updated user:', this.selectedUser);
    var usersUpdate = {
      firstname:this.selectedUser.firstname,
      lastname:this.selectedUser.lastname,
      email:this.selectedUser.email,
      phone:this.selectedUser.phone,
      userid:user.user_id,
      modified_by:user.username
    }
    
    this.userservices.UpdateUserfromAdmin(usersUpdate,this.selectedUser.user_id).subscribe((Data:any)=>{
      alert(Data.message)
      this.ngOnInit()
      window.location.reload()
    })
    
  
  }

  makeInactive(users: any) {
    const user = this.userservices.getUser();
    var deleteVariable = {
     user_id: users.user_id,
  modified_by: user.username,
  userIdwhochange: user.user_id
    }
    console.log(deleteVariable);
    this.userservices.DeleteUserByAdmin(deleteVariable).subscribe((data:any)=>{
      alert(data.message)
      window.location.reload()
    })
  }
  Active(users: any) {
    const user = this.userservices.getUser();
    var deleteVariable = {
     user_id: users.user_id,
  modified_by: user.username,
  userIdwhochange: user.user_id
    }
    console.log(deleteVariable);
    this.userservices.ActivateUserByAdmin(deleteVariable).subscribe((data:any)=>{
      alert(data.message)
      window.location.reload()
    })
  }
}


