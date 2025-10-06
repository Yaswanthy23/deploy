import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { TransactionService } from '../services/transaction.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-cust-trans-hist',
  standalone: true,
  imports: [CommonModule,ReactiveFormsModule],
  templateUrl: './cust-trans-hist.component.html',
  styleUrl: './cust-trans-hist.component.css'
})
export class CustTransHistComponent implements OnInit {
  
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
   this.router.navigate(['/CustomerAccounts']);

  }
  
}