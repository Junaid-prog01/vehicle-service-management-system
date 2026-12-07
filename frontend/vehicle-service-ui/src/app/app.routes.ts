
import { Routes } from '@angular/router';
import { DashboardComponent } from './pages/dashboard/dashboard';
import { MasterComponent } from './pages/master/master';

export const routes: Routes = [
  {
    path: '',
    component: DashboardComponent
  },
  {
    path: 'customers',
    component: MasterComponent,
    data: { type: 'customers' }
  },
  {
    path: 'vehicles',
    component: MasterComponent,
    data: { type: 'vehicles' }
  },
  {
    path: 'bookings',
    component: MasterComponent,
    data: { type: 'service-bookings' }
  },
  {
    path: 'technicians',
    component: MasterComponent,
    data: { type: 'technicians' }
  },
  {
    path: 'job-cards',
    component: MasterComponent,
    data: { type: 'job-cards' }
  },
  {
    path: '**',
    redirectTo: ''
  }
];
