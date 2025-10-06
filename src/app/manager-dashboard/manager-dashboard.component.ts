import { Component } from '@angular/core';
import { ManagerNavBarComponent } from '../manager-nav-bar/manager-nav-bar.component';
import { UsersService } from '../services/users.service';

@Component({
  selector: 'app-manager-dashboard',
  standalone: true,
  imports: [ManagerNavBarComponent],
  templateUrl: './manager-dashboard.component.html',
  styleUrl: './manager-dashboard.component.css'
})
export class ManagerDashboardComponent {
username:any;
    constructor(private services:UsersService){
      const use = this.services.getUser();
      this.username=use.username;
    }
}
