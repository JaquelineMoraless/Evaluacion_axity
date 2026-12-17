import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-customers',
  imports: [CommonModule, FormsModule],
  templateUrl: './customers.html',
  styleUrl: './customers.css'
})
export class Customers implements OnInit {

  customers: any[] = [];
  error = '';
  message = '';

  customer = {
    fullName: '',
    address: '',
    birthDate: '',
    phone: ''
  };

  constructor(private http: HttpClient, private auth: Auth) {}

  getHeaders(): HttpHeaders {
    return new HttpHeaders({
      Authorization: `Bearer ${this.auth.getToken()}`
    });
  }

  ngOnInit(): void {
    this.loadCustomers();
  }

  loadCustomers(): void {
    this.http.get<any[]>('http://localhost:8080/api/customers', {
      headers: this.getHeaders()
    }).subscribe({
      next: data => this.customers = data,
      error: () => this.error = 'No fue posible cargar los clientes.'
    });
  }

  saveCustomer(): void {
    this.error = '';
    this.message = '';

    this.http.post('http://localhost:8080/api/customers', this.customer, {
      headers: this.getHeaders()
    }).subscribe({
      next: () => {
        this.message = 'Cliente registrado correctamente.';
        this.customer = {
          fullName: '',
          address: '',
          birthDate: '',
          phone: ''
        };
        this.loadCustomers();
      },
      error: () => this.error = 'No fue posible registrar el cliente. Revisa los datos.'
    });
  }
}
