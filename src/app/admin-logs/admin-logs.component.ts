import { Component, OnInit } from '@angular/core';
import { AdminLogsView } from '../interfaces/AdminLogsView';
import { UsersService } from '../services/users.service';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminNavBarComponent } from '../admin-nav-bar/admin-nav-bar.component';

@Component({
  selector: 'app-admin-logs',
  standalone: true,
  imports: [CommonModule,FormsModule,AdminNavBarComponent],
  templateUrl: './admin-logs.component.html',
  styleUrl: './admin-logs.component.css'
})
export class AdminLogsComponent implements OnInit {
   logs: AdminLogsView[] = [];
   filteredLogs: AdminLogsView[] = [];
   paginatedLogs: AdminLogsView[] = [];
 
   searchTerm: string = '';
   currentPage: number = 1;
   pageSize: number = 5; 
   totalPages: number = 5;
   totalPagesArray: number[] = [];
 
   constructor(private router: Router,private userservices:UsersService) {}
 
 
   ngOnInit(): void {
     this.userservices.fetchAllLogs().subscribe((user:any)=>{
       this.logs=user;
       console.log(this.logs);
     
      this.paginatedLogs=user;
      })
   }
 
 
   

  
 
 
   

}
