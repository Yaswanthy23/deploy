import { Component, Input, OnInit } from '@angular/core';
import { TransactionService } from '../services/transaction.service';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-transaction-history',
  standalone:true,
  imports:[CommonModule,ReactiveFormsModule],
  templateUrl: './transaction-history.component.html',
  styleUrls: ['./transaction-history.component.scss']
})
export class TransactionHistoryComponent implements OnInit {
  
  transactions: any = [];
  loading = false;

  constructor(private txService: TransactionService,private router:Router) {}

  ngOnInit(): void {
   var accountId=this.txService.trasaction_page_variable
    if (accountId) {
      console.log("requesting");
      this.fetchTransactions(accountId);
    }
  }
  

  fetchTransactions(id:any) {
    this.loading = true;
    console.log("requesting");
    this.txService.getTransactionsByAccountId(id).subscribe({
      next: (data) => {
        this.transactions = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
      }
    });
  }
 reset()
  {   
   this.router.navigate(['/CustomerManagement']);

  }
  
}
