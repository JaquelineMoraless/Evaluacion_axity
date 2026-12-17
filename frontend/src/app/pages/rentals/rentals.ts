import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-rentals',
  imports: [CommonModule, FormsModule],
  templateUrl: './rentals.html',
  styleUrl: './rentals.css'
})
export class Rentals implements OnInit {

  rentals: any[] = [];
  customers: any[] = [];
  vehicles: any[] = [];

  error = '';
  message = '';

  loading = false;
  saving = false;
  returning = false;

  rental = {
    customerId: '',
    vehicleId: '',
    startDate: '',
    expectedEndDate: '',
    notes: ''
  };

  constructor(
    private http: HttpClient,
    private auth: Auth,
    private cdr: ChangeDetectorRef
  ) {}

  getHeaders(): HttpHeaders {
    return new HttpHeaders({
      Authorization: `Bearer ${this.auth.getToken()}`
    });
  }

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.loading = true;
    this.error = '';

    const headers = this.getHeaders();

this.http.get<any[]>('http://localhost:8080/api/customers', { headers })
  .subscribe({
    next: data => {
      this.customers = data;
      this.cdr.detectChanges();
    },
    error: () => this.error = 'No fue posible cargar los clientes.'
  });

  this.http.get<any[]>('http://localhost:8080/api/vehicles', { headers })
  .subscribe({
    next: data => {
      this.vehicles = data;
      this.cdr.detectChanges();
    },
    error: () => this.error = 'No fue posible cargar los vehículos.'
  });

    this.http.get<any[]>('http://localhost:8080/api/rentals', { headers })
      .subscribe({
        next: data => {
        this.rentals = data;
        this.loading = false;
         this.cdr.detectChanges();
       },
        error: () => {
          this.error = 'No fue posible cargar las rentas.';
          this.loading = false;
        }
      });
  }

  get availableVehicles(): any[] {
    return this.vehicles.filter(vehicle =>
      vehicle.status === 'DISPONIBLE' &&
      vehicle.hasMechanicalIssues !== true
    );
  }

  saveRental(): void {
    if (this.saving) return;

    this.error = '';
    this.message = '';
    this.saving = true;

    this.http.post(
      'http://localhost:8080/api/rentals',
      this.rental,
      { headers: this.getHeaders() }
    ).subscribe({
      next: () => {
        this.message = 'Renta registrada correctamente.';

        this.rental = {
          customerId: '',
          vehicleId: '',
          startDate: '',
          expectedEndDate: '',
          notes: ''
        };

        this.saving = false;

        this.loadData();
      },
      error: () => {
        this.error = 'No fue posible registrar la renta. Verifica los datos y la disponibilidad del vehículo.';
        this.saving = false;
      }
    });
  }

  returnVehicle(id: number): void {
    if (this.returning) return;

    if (!confirm('¿Confirmas la devolución de este vehículo?')) {
      return;
    }

    this.error = '';
    this.message = '';
    this.returning = true;

    this.http.put(
      `http://localhost:8080/api/rentals/${id}/return?hasMechanicalIssues=false`,
      {},
      { headers: this.getHeaders() }
    ).subscribe({
      next: () => {
        this.message = 'Vehículo devuelto correctamente.';
        this.returning = false;
        this.loadData();
      },
      error: () => {
        this.error = 'No fue posible registrar la devolución.';
        this.returning = false;
      }
    });
  }
}

