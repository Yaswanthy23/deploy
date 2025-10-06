import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CustomersService } from '../services/customers.service';
import { ManagerManagementView } from '../interfaces/ManagerManagementView';
import { UsersService } from '../services/users.service';
import { ManagerNavBarComponent } from '../manager-nav-bar/manager-nav-bar.component';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { AccountsService } from '../services/accounts.service';
import { Accounts } from '../interfaces/Accounts';
import { TransactionService } from '../services/transaction.service';

@Component({
  selector: 'app-account-management',
  standalone: true,
  imports: [CommonModule,FormsModule,ManagerNavBarComponent],
  templateUrl: './account-management.component.html',
  styleUrl: './account-management.component.css'
})
export class AccountManagementComponent {

// users: Accounts[] = [];
paginatedUsers: Accounts[] = [];

  searchTerm: string = '';


  constructor(private router: Router,private customerservices:CustomersService, private userservices:UsersService,private accountservices:AccountsService,private transcationService:TransactionService) {}

  transactions(user:any)
  {
    console.log(user.account_id)
    this.transcationService.getTheVariableFromTransaction(user.account_id);
    this.router.navigate(['TransactionHistory'])
  }

  loadAccounts(term:any){
    this.accountservices.fetchAllAccounts(term).subscribe((user:any)=>{
      // this.users=user;
      // console.log(this.users);
    
     this.paginatedUsers=user;
     })
  }

  getaccounts() {
     var term = this.searchTerm;
    console.log(term);
    this.loadAccounts(term);
  }

  addCoustomer() {
    this.router.navigate(['/AccountsRegistration'])
  }
  selectedUser: any = null;

  modifyUser(user: any) {
    console.log('Modify user:', user);
    this.selectedUser =  user ;
  }

  cancelEdit() {
    this.selectedUser = null;
  }
 
  UpdateAccountStatus(){
    const user = this.userservices.getUser();
    
    var acc={
      account_id:this.selectedUser.account_id,
      type:this.selectedUser.type,
      userid:user.user_id,
      username:user.username
    }
    this.changestatus(acc);
  }
  changestatus(data:any)
  {
    console.log(data);
    this.accountservices.changestatus(data).subscribe((user:any)=>{

     alert(user.message);
     this.selectedUser = null;
     window.location.reload();

     })
  }
}



