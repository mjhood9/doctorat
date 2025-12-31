import { Routes } from '@angular/router';
import {LoginComponent} from './components/login/login';
import {RegisterComponent} from './components/register/register';
import {HomeEncadrent} from './components/encadrent/home/home';
import {HomeAdmin} from "./components/admin/home/home";
import {HomeCandidat} from "./components/candidat/home/home";
import {UserList} from "./components/admin/user-list/user-list";
import {AddUser} from './components/admin/add-user/add-user';
import {EditUser} from './components/admin/edit-user/edit-user';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'encadrant', component: HomeEncadrent },
  { path: 'candidat', component: HomeCandidat },
  { path: 'admin', component: HomeAdmin },
  { path: 'admin/user-list', component: UserList },
  { path: 'admin/add-user', component: AddUser },
  { path: 'admin/edit-user', component: EditUser },
  { path: '', redirectTo: '/login', pathMatch: 'full' }
];
