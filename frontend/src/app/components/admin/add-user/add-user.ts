import { Component } from '@angular/core';
import {CommonModule} from '@angular/common';
import {Adminnavbar} from '../../../widgets/adminnavbar/adminnavbar';
import {FormsModule} from '@angular/forms';
import {RouterModule} from '@angular/router';

@Component({
  selector: 'app-add-user',
  imports: [CommonModule, Adminnavbar, FormsModule, RouterModule],
  templateUrl: './add-user.html',
  styleUrl: './add-user.css',
})
export class AddUser {

}
