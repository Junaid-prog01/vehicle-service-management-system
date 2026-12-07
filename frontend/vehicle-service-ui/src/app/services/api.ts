
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface DashboardData {
  jobsByStatus: {
    OPEN: number;
    IN_PROGRESS: number;
    ON_HOLD: number;
    COMPLETED: number;
    DELIVERED: number;
  };
  delayedJobs: any[];
  upcomingJobs: any[];
}

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  private readonly apiUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getAll(endpoint: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/${endpoint}`);
  }

  create(endpoint: string, data: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/${endpoint}`, data);
  }

  update(endpoint: string, id: number, data: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/${endpoint}/${id}`, data);
  }

  delete(endpoint: string, id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${endpoint}/${id}`);
  }

  getDashboard(): Observable<DashboardData> {
    return this.http.get<DashboardData>(
      `${this.apiUrl}/job-cards/dashboard`
    );
  }

  updateJobStatus(id: number, status: string): Observable<any> {
    return this.http.patch(
      `${this.apiUrl}/job-cards/${id}/status`,
      null,
      { params: { status } }
    );
  }
}
