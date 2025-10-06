import { Component, OnInit } from '@angular/core';
import { BankAccounts } from '../interfaces/bank-accounts';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { UsersService } from '../services/users.service';
import { TransactionService } from '../services/transaction.service';
import { CustomerNavBarComponent } from '../customer-nav-bar/customer-nav-bar.component';

@Component({
  selector: 'app-customer-accounts',
  standalone: true,
  imports: [CommonModule,FormsModule,CustomerNavBarComponent],
  templateUrl: './customer-accounts.component.html',
  styleUrl: './customer-accounts.component.css'
})
export class CustomerAccountsComponent implements OnInit {

users:any;
  paginatedUsers: BankAccounts[] = [];



  constructor(private router: Router,private services:TransactionService,private userservices:UsersService) {}


  ngOnInit(): void {
    this.services.getCustIdByUserId(this.userservices.user_details_after_login.user_id).subscribe((user:any)=>{
      this.users=user.cust_id;
      console.log(this.users);
      if(this.users!=0)
      {
        this.fetchaccounts(this.users);
      }
    
     this.paginatedUsers=user;
     })
  }
  fetchaccounts(data:any)
  {
    this.services.fetchallaccounts(data).subscribe((datas:any)=>
    {
      this.paginatedUsers=datas;
    })
  }

  selectedUser: any = null;

  transaction(user:any) {
    this.services.getTheVariableFromTransaction(user.account_id)
    this.router.navigate(['CustTransHist'])
  }


  

}



