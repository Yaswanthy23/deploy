import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { UsersService } from '../services/users.service';
import { AccountsService } from '../services/accounts.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-account-registration',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './account-registration.component.html',
  styleUrl: './account-registration.component.css'
})
export class AccountRegistrationComponent {
  account = {
    accountId: '',
    accountType: ''
  };
  constructor(private userservices:UsersService,private accountServices:AccountsService,private router:Router){}
  onSubmit() {
    const user = this.userservices.getUser();
    console.log('Form submitted:', this.account);
    var accountDetails = {
      cust_id: this.account.accountId,
      acc_type: this.account.accountType,
      useridchange: user.user_id,
      username: user.username
    }
    this.accountServices.createAccount(accountDetails).subscribe((data:any)=>{
      alert(JSON.stringify(data))
      this.router.navigate(['AccountManagement'])

    })
    
  }

}




