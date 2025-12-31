import { Component } from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormsModule} from '@angular/forms';
import {RouterModule} from '@angular/router';
import {Adminnavbar} from '../../../widgets/adminnavbar/adminnavbar';

@Component({
  selector: 'app-edit-user',
  imports: [CommonModule, FormsModule, RouterModule, Adminnavbar],
  templateUrl: './edit-user.html',
  styleUrl: './edit-user.css',
})
export class EditUser {

}
