import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Transaction } from '../interfaces/transaction';
import { CommonModule } from '@angular/common';
import { UsersService } from '../services/users.service';
import { TransactionService } from '../services/transaction.service';
import { ManagerNavBarComponent } from '../manager-nav-bar/manager-nav-bar.component';



@Component({
  selector: 'app-transaction',
  standalone:true,
  imports:[FormsModule,CommonModule,ManagerNavBarComponent],
  templateUrl: './transaction.component.html',
  styleUrls: ['./transaction.component.css']
})
export class TransactionComponent {

  constructor(private userservices:UsersService,private transactionservice:TransactionService){}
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
    if (this.transaction.type === 'TRANSFER') {
      return (
        this.transaction.fromAccount === this.transaction.confirmFromAccount &&
        this.transaction.toAccount === this.transaction.confirmToAccount
      );
    }
    else if(this.transaction.type === 'DEPOSIT')
    {
      return this.transaction.toAccount === this.transaction.confirmToAccount;
  
    }
    
    return this.transaction.fromAccount === this.transaction.confirmFromAccount;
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