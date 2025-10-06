import { Component } from '@angular/core';
import { AdminNavBarComponent } from '../admin-nav-bar/admin-nav-bar.component';
import { UsersService } from '../services/users.service';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [AdminNavBarComponent],
  templateUrl: './admin-dashboard.component.html',
  styleUrl: './admin-dashboard.component.css'
})
export class AdminDashboardComponent {
  username:any;
    constructor(private services:UsersService){
      const use = this.services.getUser();
      this.username=use.username;
    }

}
