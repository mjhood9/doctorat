import { Component } from '@angular/core';
import {Encadrentnavbar} from '../../../widgets/encadrentnavbar/encadrentnavbar';
import {CommonModule} from '@angular/common';

@Component({
  selector: 'app-home',
  imports: [CommonModule, Encadrentnavbar],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class HomeEncadrent {

}
