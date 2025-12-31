import { Component } from '@angular/core';
import {CommonModule} from '@angular/common';
import {Adminnavbar} from '../../../widgets/adminnavbar/adminnavbar';
import {RouterModule} from '@angular/router';

@Component({
  selector: 'app-user-list',
  imports: [CommonModule, Adminnavbar, RouterModule],
  templateUrl: './user-list.html',
  styleUrl: './user-list.css',
})
export class UserList {

}
