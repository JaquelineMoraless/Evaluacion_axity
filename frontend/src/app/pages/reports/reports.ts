import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Router } from '@angular/router';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-reports',
  imports: [CommonModule],
  templateUrl: './reports.html',
  styleUrl: './reports.css'
})
export class Reports implements OnInit {

  report: any = null;
  error = '';
  loading = true;

  constructor(
    private http: HttpClient,
    private auth: Auth,
    private router: Router,
    private cdr: ChangeDetectorRef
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
      this.loading = false;
      this.cdr.detectChanges();
},
      error: (err) => {
      console.error('Error al cargar reportes:', err);
      this.error = 'No fue posible cargar los reportes.';
      this.loading = false;
      this.cdr.detectChanges();
}
    });
  }

  volver(): void {
    this.router.navigate(['/dashboard']);
  }
}
