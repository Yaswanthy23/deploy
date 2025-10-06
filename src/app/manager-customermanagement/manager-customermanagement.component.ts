import { Component } from '@angular/core';
import { AdminManagementView } from '../interfaces/AdminManagementView';
import { Router } from '@angular/router';
import { UsersService } from '../services/users.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ManagerNavBarComponent } from '../manager-nav-bar/manager-nav-bar.component';
import { ManagerManagementView } from '../interfaces/ManagerManagementView';
import { CustomersService } from '../services/customers.service';

@Component({
  selector: 'app-manager-customermanagement',
  standalone: true,
  imports: [CommonModule,FormsModule,ManagerNavBarComponent],
  templateUrl: './manager-customermanagement.component.html',
  styleUrl: './manager-customermanagement.component.css'
})
export class ManagerCustomermanagementComponent {

users: ManagerManagementView[] = [];
  filteredUsers: ManagerManagementView[] = [];
  paginatedUsers: ManagerManagementView[] = [];

  searchTerm: string = '';

  constructor(private router: Router,private customerservices:CustomersService, private userservices:UsersService) {}


  ngOnInit(): void {
    // this.userservices.fetchAllCustUsers().subscribe((user:any)=>{
    //   this.users=user;
    //   console.log(this.users);
    
    //  this.paginatedUsers=user;
    //  })
    this.loadCustomers();
  }

  loadCustomers(){
    this.customerservices.fetchAllCustomers().subscribe((user:any)=>{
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
      user.ssn?.toString().includes(term) ||
      user.firstname?.toLowerCase().includes(term) ||
      user.lastname?.toLowerCase().includes(term)
    );
    this.paginatedUsers = this.filteredUsers;
  }

  addCoustomer() {
    this.router.navigate(['/CustomerRegisteration'])
  }
  selectedUser: any = null;
  constselectedUser: any = null;

  modifyUser(user: any) {
    
    console.log('Modify user:', user);

    this.selectedUser = { ...user };
    this.constselectedUser = { ...user };
    console.log(this.selectedUser);
  }

  cancelEdit() {
    this.selectedUser = null;
  }

  submitEdit(){
    const user = this.userservices.getUser();
 
    var customer={
      userid: user.user_id,
      username: user.username,
      customer_id: this.selectedUser.c_id,
      address: this.selectedUser.address,
      state: this.selectedUser.state,
      city: this.selectedUser.city,
      postalcode: this.selectedUser.postelCode,
      isverified: true
    }
    this.customerservices.modifyCustomerbyManager(customer).subscribe((data:any)=>{
      alert(JSON.stringify(data.message))
      this.selectedUser = null;
      window.location.reload();
    })
  
  }

  makeInactive(users: any) {
    const user = this.userservices.getUser();
    var delteUser={
    user_id: users.user_id,
    modified_by: user.username,
    userIdwhochange: user.user_id,
    }
  
    this.userservices.DeleteUserByAdmin(delteUser).subscribe((data)=>{
      alert(JSON.stringify(data))
      this.selectedUser = null;
      window.location.reload();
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



