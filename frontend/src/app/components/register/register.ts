import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class RegisterComponent {
  // Le constructeur est correct
  constructor(private authService: AuthService, private router: Router) {}

  onRegister(formData: any) {
    // On s'assure que le formulaire n'est pas vide
    if (!formData) return;

    const result = this.authService.register(formData);

    if (result.success) {
      alert('Inscription réussie ! Veuillez vous connecter.');
      this.router.navigate(['/login']);
    } else {
      alert('Erreur lors de l\'inscription.');
    }
  }
}
