import { Component } from '@angular/core';
import { UsersService } from '../services/users.service';
import { TransactionService } from '../services/transaction.service';
import { Transaction } from '../interfaces/transaction';
import { CustomerNavBarComponent } from '../customer-nav-bar/customer-nav-bar.component';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-customer-transcation',
  standalone: true,
  imports: [CustomerNavBarComponent,CommonModule,FormsModule],
  templateUrl: './customer-transcation.component.html',
  styleUrl: './customer-transcation.component.css'
})
export class CustomerTranscationComponent  {

constructor(private userservices:UsersService,private transactionservice:TransactionService){}
accounts: any[] = [];
users:any;
ngOnInit() {
  this.transactionservice.getCustIdByUserId(this.userservices.user_details_after_login.user_id).subscribe((user:any)=>{
      this.users=user.cust_id;
      console.log(this.users);
      if(this.users!=0)
      {
        this.transactionservice.fetchallaccounts(this.users).subscribe((datas:any)=>
    {
      this.accounts=datas;
    })
      }
     })}

  transaction: Transaction = {
    type: '',
    fromAccount: '',
    confirmFromAccount: '',
    toAccount: '',
    confirmToAccount: '',
    amount: null
  };

 
  onSubmit(form: any): void {
    const user = this.userservices.getUser();
    if (form.valid && this.isValidMatch()) {
      var trans={
      fromacc_id: this.transaction.fromAccount,
      toacc_id: this.transaction.toAccount,
      amount: this.transaction.amount,
      type: this.transaction.type,
      user_id: user.user_id,
      username: user.username
      }
      console.log(trans);
      this.transactionservice.posttransfer(trans).subscribe((Data:any)=>{
        alert(Data.message);

      })
  
      this.resetForm();
    }
  }

  // Checks matching account numbers depending on transaction type
  isValidMatch(): boolean {

      return (
        this.transaction.toAccount === this.transaction.confirmToAccount
      );
    
  }

  // Reset the form after successful submission
  resetForm(): void {
    this.transaction = {
      type: '',
      fromAccount: '',
      confirmFromAccount: '',
      toAccount: '',
      confirmToAccount: '',
      amount: null
    };
  }
}
