import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-vehicles',
  imports: [CommonModule, FormsModule],
  templateUrl: './vehicles.html',
  styleUrl: './vehicles.css'
})
export class Vehicles implements OnInit {

  vehicles: any[] = [];
  error = '';
  message = '';

  vehicle = {
    categoryId: 1,
    brand: '',
    model: '',
    year: new Date().getFullYear(),
    licensePlate: '',
    color: '',
    dailyRate: 0,
    hasMechanicalIssues: false,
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
    this.loadVehicles();
  }

  loadVehicles(): void {
    this.http.get<any[]>(
      'http://localhost:8080/api/vehicles',
      { headers: this.getHeaders() }
    ).subscribe({
     next: data => {
    this.vehicles = data;
    this.cdr.detectChanges();
   },
       error: () => this.error = 'No fue posible cargar los vehículos.'
    });
  }

  saveVehicle(): void {
    this.error = '';
    this.message = '';

    this.http.post(
      'http://localhost:8080/api/vehicles',
      this.vehicle,
      { headers: this.getHeaders() }
    ).subscribe({
      next: () => {
        this.message = 'Vehículo registrado correctamente.';
        this.vehicle = {
          categoryId: 1,
          brand: '',
          model: '',
          year: new Date().getFullYear(),
          licensePlate: '',
          color: '',
          dailyRate: 0,
          hasMechanicalIssues: false,
          notes: ''
        };
        this.loadVehicles();
      },
      error: () => this.error = 'No fue posible registrar el vehículo. Verifica los datos.'
    });
  }

  deleteVehicle(id: number): void {
    if (!confirm('¿Deseas eliminar este vehículo?')) return;

    this.http.delete(
      `http://localhost:8080/api/vehicles/${id}`,
      { headers: this.getHeaders() }
    ).subscribe({
      next: () => {
        this.message = 'Vehículo eliminado.';
        this.loadVehicles();
      },
      error: () => this.error = 'No se puede eliminar el vehículo. Puede tener rentas asociadas.'
    });
  }
}
