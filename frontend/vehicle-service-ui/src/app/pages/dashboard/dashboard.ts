
import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService, DashboardData } from '../../services/api';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class DashboardComponent implements OnInit {

  dashboard: DashboardData | null = null;
  loading = true;
  error = '';

  constructor(
    private api: ApiService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadDashboard();
  }

  loadDashboard(): void {
    this.loading = true;
    this.error = '';

    this.api.getDashboard().subscribe({
      next: (data: DashboardData) => {
        console.log('Dashboard data:', data);

        this.dashboard = data;
        this.loading = false;

        this.cdr.detectChanges();
      },

      error: (err: unknown) => {
        console.error('Dashboard error:', err);

        this.error = 'Unable to load dashboard.';
        this.loading = false;

        this.cdr.detectChanges();
      }
    });
  }

  count(status: keyof DashboardData['jobsByStatus']): number {
    return this.dashboard?.jobsByStatus?.[status] ?? 0;
  }
}
