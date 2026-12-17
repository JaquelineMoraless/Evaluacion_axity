import { Routes } from '@angular/router';
import { Login } from './pages/login/login';
import { Dashboard } from './pages/dashboard/dashboard';
import { Vehicles } from './pages/vehicles/vehicles';
import { Customers } from './pages/customers/customers';
import { Rentals } from './pages/rentals/rentals';
import { Reports } from './pages/reports/reports';

export const routes: Routes = [
  { path: '', component: Login },
  { path: 'dashboard', component: Dashboard },
  { path: 'vehicles', component: Vehicles },
  { path: 'customers', component: Customers },
  { path: 'rentals', component: Rentals },
  { path: 'reports', component: Reports },
  { path: '**', redirectTo: '' }
];
