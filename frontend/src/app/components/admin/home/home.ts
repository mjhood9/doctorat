import { Component } from '@angular/core';
import {CommonModule} from '@angular/common';
import {Adminnavbar} from '../../../widgets/adminnavbar/adminnavbar';

@Component({
  selector: 'app-home',
  imports: [CommonModule, Adminnavbar],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class HomeAdmin {

}
