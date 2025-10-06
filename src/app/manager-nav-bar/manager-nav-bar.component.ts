import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-manager-nav-bar',
  standalone: true,
  imports:  [RouterLink],
  templateUrl: './manager-nav-bar.component.html',
  styleUrl: './manager-nav-bar.component.css'
})
export class ManagerNavBarComponent {

}
