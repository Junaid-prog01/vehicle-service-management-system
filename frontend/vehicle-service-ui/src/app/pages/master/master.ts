
import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { ApiService } from '../../services/api';
import { required } from '@angular/forms/signals';


interface SelectOption {
  value: number | string;
  label: string;
}

interface FieldConfig {
  key: string;
  label: string;
  type?: string;
  required?: boolean;
  options?: SelectOption[];
  min?: number;
}

interface ColumnConfig {
  key: string;
  label: string;
}

@Component({
  selector: 'app-master',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './master.html',
  styleUrl: './master.css'
})
export class MasterComponent implements OnInit {

  type = '';
  title = '';
  description = '';
  endpoint = '';
  idField = '';

  records: any[] = [];
  fields: FieldConfig[] = [];
  columns: ColumnConfig[] = [];

  customers: any[] = [];
  vehicles: any[] = [];
  bookings: any[] = [];
  technicians: any[] = [];

  form: Record<string, any> = {};
  editingId: number | null = null;

  loading = false;
  saving = false;
  error = '';
  message = '';
  showForm = false;

  constructor(
    private route: ActivatedRoute,
    private api: ApiService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.route.data.subscribe(data => {
      this.type = String(data['type'] || '');
      this.configurePage();
      this.resetForm();
      this.loadRecords();
      this.loadLookups();
    });
  }

  configurePage(): void {
    const configurations: Record<string, any> = {
      customers: {
        title: 'Customer Management',
        description: 'Register and manage service centre customers',
        endpoint: 'customers',
        idField: 'customerId',
        fields: [
          { key: 'customerCode', label: 'Customer Code', required: true },
          { key: 'fullName', label: 'Full Name', required: true },
          { key: 'phone', label: 'Phone Number', required: true },
          { key: 'email', label: 'Email', type: 'email' },
          { key: 'address', label: 'Address' }
        ],
        columns: [
          { key: 'customerCode', label: 'Customer Code' },
          { key: 'fullName', label: 'Customer Name' },
          { key: 'phone', label: 'Phone' },
          { key: 'email', label: 'Email' },
          { key: 'address', label: 'Address' }
        ]
      },

      vehicles: {
        title: 'Vehicle Management',
        description: 'Register vehicles and connect them with customers',
        endpoint: 'vehicles',
        idField: 'vehicleId',
        fields: [
          { key: 'registrationNumber', label: 'Registration Number', required: true },
          { key: 'make', label: 'Vehicle Make', required: true },
          { key: 'model', label: 'Vehicle Model', required: true },
          { key: 'year', label: 'Manufacturing Year', type: 'number', required: true },
          { key: 'odometerReading', label: 'Odometer Reading (KM)', type: 'number', required: true, min: 0},
          { key: 'fuelType', label: 'Fuel Type', required: true },
          { key: 'customerId', label: 'Customer', type: 'select', required: true }
        ],
        columns: [
          { key: 'registrationNumber', label: 'Registration Number' },
          { key: 'make', label: 'Make' },
          { key: 'model', label: 'Model' },
          { key: 'year', label: 'Year' },
          { key: 'odometerReading', label: 'Odometer (KM)' },
          { key: 'fuelType', label: 'Fuel Type' },
          { key: 'customer.fullName', label: 'Customer' }
        ]
      },

      'service-bookings': {
        title: 'Service Bookings',
        description: 'Schedule and manage vehicle service appointments',
        endpoint: 'service-bookings',
        idField: 'bookingId',
        fields: [
          { key: 'bookingNumber', label: 'Booking Number'   , required: true },
          { key: 'vehicleId', label: 'Vehicle', type: 'select', required: true },
          { key: 'bookingDate', label: 'Booking Date', type: 'date', required: true },
          { key: 'preferredDate', label: 'Preferred Service Date', type: 'date', required: true },
          { key: 'complaint', label: 'Customer Complaint', type: 'textarea', required: true },
          { key: 'bookingStatus', label: 'Booking Status', required: true }
        ],
        columns: [
          { key: 'bookingNumber', label: 'Booking Number' },
          { key: 'vehicle.registrationNumber', label: 'Vehicle' },
          { key: 'bookingDate', label: 'Booking Date' },
          { key: 'preferredDate', label: 'Preferred Date' },
          { key: 'bookingStatus', label: 'Status' }
        ]
      },

      technicians: {
        title: 'Technician Management',
        description: 'Manage workshop technicians and their availability',
        endpoint: 'technicians',
        idField: 'technicianId',
        fields: [
          { key: 'technicianCode', label: 'Technician Code', required: true },
          { key: 'fullName', label: 'Full Name', required: true },
          { key: 'skillArea', label: 'Skill Area', required: true },
          { key: 'phone', label: 'Phone Number', required: true },
          { key: 'availabilityStatus', label: 'Availability Status', required: true }
        ],
        columns: [
          { key: 'technicianCode', label: 'Technician Code' },
          { key: 'fullName', label: 'Technician Name' },
          { key: 'skillArea', label: 'Skill Area' },
          { key: 'phone', label: 'Phone' },
          { key: 'availabilityStatus', label: 'Availability' }
        ]
      },

      'job-cards': {
        title: 'Job Card Management',
        description: 'Create job cards, assign technicians and monitor service progress',
        endpoint: 'job-cards',
        idField: 'jobCardId',
        fields: [
          { key: 'jobCardNumber', label: 'Job Card Number', required: true },
          { key: 'bookingId', label: 'Service Booking', type: 'select', required: true },
          { key: 'technicianId', label: 'Assign Technician', type: 'select', required: true },
          { key: 'openedDate', label: 'Opened Date', type: 'date', required: true },
          { key: 'promisedDate', label: 'Promised Date', type: 'date', required: true },
          { key: 'labourEstimate', label: 'Labour Estimate (₹)', type: 'number', required: true, min: 0 },
          {
            key: 'jobStatus',
            label: 'Job Status',
            type: 'select',
            required: true,
            options: [
              { value: 'OPEN', label: 'Open' },
              { value: 'IN_PROGRESS', label: 'In Progress' },
              { value: 'ON_HOLD', label: 'On Hold' },
              { value: 'COMPLETED', label: 'Completed' },
              { value: 'DELIVERED', label: 'Delivered' }
            ]
          },
          { key: 'completionNotes', label: 'Service Tasks / Completion Notes', type: 'textarea' }
        ],
        columns: [
          { key: 'jobCardNumber', label: 'Job Card' },
          { key: 'booking.vehicle.registrationNumber', label: 'Vehicle' },
          { key: 'technician.fullName', label: 'Technician' },
          { key: 'openedDate', label: 'Opened Date' },
          { key: 'promisedDate', label: 'Promised Date' },
          { key: 'labourEstimate', label: 'Estimate (₹)' },
          { key: 'jobStatus', label: 'Status' }
        ]
      }
    };

    const config = configurations[this.type];

    if (!config) {
      this.error = 'Page configuration not found.';
      return;
    }

    this.title = config.title;
    this.description = config.description;
    this.endpoint = config.endpoint;
    this.idField = config.idField;
    this.fields = config.fields;
    this.columns = config.columns;
  }

  
loadRecords(): void {
  if (!this.endpoint) {
    console.error('Endpoint is empty');
    return;
  }

  this.loading = true;
  this.error = '';

  console.log('Requesting endpoint:', this.endpoint);

  this.api.getAll(this.endpoint).subscribe({
    next: (data: any[]) => {
      console.log('Master API response:', data);

      this.records = Array.isArray(data) ? data : [];
      this.loading = false;
      this.cdr.detectChanges();

      console.log('Records loaded:', this.records.length);
    },

    error: (err: any) => {
      console.error('Master API error:', err);

      this.loading = false;
      this.error = err?.message || 'Unable to load records.';
      this.cdr.detectChanges();
    },

    complete: () => {
      console.log('Master API request completed');
    }
  });
}


  loadLookups(): void {
    this.api.getAll('customers').subscribe({
      next: data => this.customers = data || [],
      error: err => console.error('Could not load customers:', err)
    });

    this.api.getAll('vehicles').subscribe({
      next: data => this.vehicles = data || [],
      error: err => console.error('Could not load vehicles:', err)
    });

    this.api.getAll('service-bookings').subscribe({
      next: data => this.bookings = data || [],
      error: err => console.error('Could not load bookings:', err)
    });

    this.api.getAll('technicians').subscribe({
      next: data => this.technicians = data || [],
      error: err => console.error('Could not load technicians:', err)
    });
  }

  getOptions(field: FieldConfig): SelectOption[] {
    if (field.options) return field.options;

    if (field.key === 'customerId') {
      return this.customers.map(customer => ({
        value: customer.customerId,
        label: `${customer.customerCode || ''} - ${customer.fullName || ''}`
      }));
    }

    if (field.key === 'vehicleId') {
      return this.vehicles.map(vehicle => ({
        value: vehicle.vehicleId,
        label: `${vehicle.registrationNumber} - ${vehicle.make || ''} ${vehicle.model || ''}`
      }));
    }

    if (field.key === 'bookingId') {
      return this.bookings.map(booking => ({
        value: booking.bookingId,
        label: `${booking.bookingNumber} - ${booking.vehicle?.registrationNumber || ''}`
      }));
    }

    if (field.key === 'technicianId') {
      return this.technicians.map(technician => ({
        value: technician.technicianId,
        label: `${technician.technicianCode} - ${technician.fullName}`
      }));
    }

    return [];
  }

  resetForm(): void {
    this.form = {};

    for (const field of this.fields) {
      if (field.type === 'number') {
        this.form[field.key] = field.min ?? 0;
      } else {
        this.form[field.key] = '';
      }
    }

    this.editingId = null;
  }

  openCreateForm(): void {
    this.resetForm();
    this.message = '';
    this.error = '';
    this.showForm = true;
  }

  closeForm(): void {
    this.showForm = false;
    this.resetForm();
  }

  editRecord(record: any): void {
    this.resetForm();

    this.editingId = record[this.idField];

    for (const field of this.fields) {
      const key = field.key;

      if (key === 'customerId') {
        this.form[key] = record.customer?.customerId ?? '';
      } else if (key === 'vehicleId') {
        this.form[key] = record.vehicle?.vehicleId ?? '';
      } else if (key === 'bookingId') {
        this.form[key] = record.booking?.bookingId ?? '';
      } else if (key === 'technicianId') {
        this.form[key] = record.technician?.technicianId ?? '';
      } else {
        this.form[key] = record[key] ?? '';
      }
    }

    this.message = '';
    this.error = '';
    this.showForm = true;
  }

  buildPayload(): Record<string, any> {
    const payload: Record<string, any> = { ...this.form };

    if (this.type === 'vehicles') {
      const customerId = Number(payload['customerId']);
      delete payload['customerId'];
      payload['customer'] = { customerId };
      payload['year'] = Number(payload['year']);
      payload['odometerReading'] = Number(payload['odometerReading']);
    }

    if (this.type === 'service-bookings') {
      const vehicleId = Number(payload['vehicleId']);
      delete payload['vehicleId'];
      payload['vehicle'] = { vehicleId };
    }

    if (this.type === 'job-cards') {
      const bookingId = Number(payload['bookingId']);
      const technicianId = Number(payload['technicianId']);

      delete payload['bookingId'];
      delete payload['technicianId'];

      payload['booking'] = { bookingId };
      payload['technician'] = { technicianId };
      payload['labourEstimate'] = Number(payload['labourEstimate']);
    }

    if (this.type === 'vehicles') {
      payload['year'] = Number(payload['year']);
    }

    return payload;
  }

  saveRecord(): void {
    this.error = '';
    this.message = '';

    for (const field of this.fields) {
      if (field.required && (
        this.form[field.key] === '' ||
        this.form[field.key] === null ||
        this.form[field.key] === undefined
      )) {
        this.error = `${field.label} is required.`;
        return;
      }
    }

    if (
      this.type === 'job-cards' &&
      this.form['promisedDate'] < this.form['openedDate']
    ) {
      this.error = 'Promised date cannot be earlier than opened date.';
      return;
    }
    if (this.type === 'service-bookings') {
        const today = new Date().toISOString().split('T')[0];

    if (this.form['bookingDate'] > today) {
        this.error = 'Booking date cannot be in the future.';
        return;
    }
  
    if (this.form['preferredDate'] < this.form['bookingDate']) {
        this.error = 'Preferred service date cannot be before booking date.';
        return;
    }
    }

    this.saving = true;
    const payload = this.buildPayload();

    const request = this.editingId !== null
      ? this.api.update(this.endpoint, this.editingId, payload)
      : this.api.create(this.endpoint, payload);

    request.subscribe({
      next: () => {
        this.saving = false;
        this.message = this.editingId !== null
          ? 'Record updated successfully.'
          : 'Record created successfully.';

        this.showForm = false;
        this.resetForm();
        this.loadRecords();
        this.loadLookups();
      },
      error: (err: any) => {
        console.error('Save record error:', err);
        this.saving = false;
        this.error = err?.error?.message ||
          'Unable to save record. Check the entered details and backend response.';
      }
    });
  }

  deleteRecord(record: any): void {
    const id = record[this.idField];

    if (
      this.type === 'job-cards' &&
      ['COMPLETED', 'DELIVERED'].includes(
        String(record.jobStatus).toUpperCase().replaceAll(' ', '_')
      )
    ) {
      alert('Completed or delivered job cards cannot be deleted.');
      return;
    }

    if (!confirm('Are you sure you want to delete this record?')) {
      return;
    }

    this.api.delete(this.endpoint, id).subscribe({
      next: () => {
        this.message = 'Record deleted successfully.';
        this.loadRecords();
      },
      error: (err: any) => {
        console.error('Delete error:', err);
        this.error = err?.error?.message ||
          'Unable to delete this record. It may be linked to another record.';
      }
    });
  }

  changeStatus(record: any, status: string): void {
    const id = record[this.idField];

    if (this.type !== 'job-cards') return;

    this.api.updateJobStatus(id, status).subscribe({
      next: () => {
        this.message = 'Job status updated successfully.';
        this.loadRecords();
      },
      error: (err: any) => {
        console.error('Status update error:', err);
        this.error = err?.error?.message || 'Unable to update job status.';
      }
    });
  }

  display(record: any, path: string): string {
    const value = path.split('.').reduce(
      (current: any, key: string) => current?.[key],
      record
    );

    if (value === null || value === undefined || value === '') {
      return '-';
    }

    return String(value);
  }

  getStatusClass(status: any): string {
    const value = String(status || '').toUpperCase().replaceAll(' ', '_');

    switch (value) {
      case 'OPEN':
      case 'PENDING':
        return 'status-open';

      case 'IN_PROGRESS':
      case 'CONFIRMED':
      case 'AVAILABLE':
        return 'status-progress';

      case 'ON_HOLD':
      case 'CANCELLED':
      case 'BUSY':
        return 'status-hold';

      case 'COMPLETED':
        return 'status-completed';

      case 'DELIVERED':
        return 'status-delivered';

      default:
        return 'status-default';
    }
  }
}
