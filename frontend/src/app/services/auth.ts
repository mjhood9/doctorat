import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private USERS_KEY = 'static_users';

  // SIGN UP: Save to localStorage
  register(user: any) {
    user.role = user.role || 'CANDIDAT';
    const users = JSON.parse(localStorage.getItem(this.USERS_KEY) || '[]');
    users.push(user);
    localStorage.setItem(this.USERS_KEY, JSON.stringify(users));
    return { success: true, message: 'User registered locally!' };
  }

  // SIGN IN: Check against localStorage
  login(identifier: string, pass: string) {
    const users = JSON.parse(localStorage.getItem(this.USERS_KEY) || '[]');
    const found = users.find((u: any) =>
      (u.username === identifier || u.email === identifier) && u.password === pass
    );
    return found ? { success: true, user: found } : { success: false };
  }
}
// Simulation des rôles possibles
export type UserRole = 'ADMIN' | 'CANDIDAT' | 'ENCADRANT';


