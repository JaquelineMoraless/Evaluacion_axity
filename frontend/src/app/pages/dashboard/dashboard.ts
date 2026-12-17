import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Router, RouterLink } from '@angular/router';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-dashboard',
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class Dashboard implements OnInit {

  report: any = null;
  error = '';

  constructor(
    private http: HttpClient,
    private auth: Auth,
    private router: Router
  ) {}

  ngOnInit(): void {
    const token = this.auth.getToken();

    const headers = new HttpHeaders({
      Authorization: `Bearer ${token}`
    });

    this.http.get<any>(
      'http://localhost:8080/api/reports/summary',
      { headers }
    ).subscribe({
      next: (data) => {
        this.report = data;
      },
      error: () => {
        this.error = 'No fue posible cargar los reportes.';
      }
    });
  }

  goToVehicles(): void {
    this.router.navigate(['/vehicles']);
  }

  goToCustomers(): void {
    this.router.navigate(['/customers']);
  }

  goToRentals(): void {
  this.router.navigate(['/rentals']);
  }

  logout(): void {
    this.auth.logout();
    window.location.href = '/';
  }
}
