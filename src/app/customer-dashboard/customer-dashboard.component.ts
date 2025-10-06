import { Component } from '@angular/core';
import { CustomerNavBarComponent } from '../customer-nav-bar/customer-nav-bar.component';
import { UsersService } from '../services/users.service';

@Component({
  selector: 'app-customer-dashboard',
  standalone: true,
  imports: [CustomerNavBarComponent],
  templateUrl: './customer-dashboard.component.html',
  styleUrl: './customer-dashboard.component.css'
})
export class CustomerDashboardComponent {
  username:any;
  constructor(private services:UsersService){
    const use = this.services.getUser();
    this.username=use.username;
  }
  
  

}
