# Vehicle Service Centre Management System — Frontend

The frontend of the Vehicle Service Centre Job Card Management System is a web-based user interface developed using Angular. It provides an interactive platform for managing customers, vehicles, service bookings, technicians, and job cards.

The frontend communicates with the Spring Boot backend through REST APIs and displays information retrieved from the MySQL database.

## Objective

To provide a user-friendly and responsive interface that allows service centre staff to manage daily workshop operations, maintain records, schedule vehicle servicing, assign technicians, and monitor job card progress.

## Scope

- Angular-based frontend application.
- Customer registration and management.
- Vehicle registration and management.
- Service booking and appointment management.
- Technician information management.
- Job card creation and management.
- Service task and estimated charge management, where implemented.
- Integration with Spring Boot REST APIs.
- Form validation and user feedback.
- Out of scope: backend business logic, direct database operations, payment gateway, GPS tracking, and authentication unless separately implemented.

## Features

- **Dashboard:** Provides an overview of service centre activities and access to the main application modules.
- **Customer Management:** Add, view, edit, search, and manage customer information.
- **Vehicle Management:** Register vehicles, maintain vehicle details, and associate vehicles with customers.
- **Service Booking:** Create service appointments, select vehicles, enter complaints, and manage booking information.
- **Technician Management:** View and manage technician details, skills, and availability.
- **Job Card Management:** Create job cards, assign technicians, maintain service dates, and update job status.
- **Service Task Management:** Display and manage service activities associated with job cards, if supported by the backend.
- **Form Validation:** Validate required fields, input formats, and user selections.
- **API Integration:** Communicate with the Spring Boot backend using HTTP requests.
- **Data Management:** Display records retrieved from the backend and support CRUD operations.

## Technology

| Component | Technology |
|---|---|
| Frontend Framework | Angular |
| Programming Language | TypeScript |
| UI Structure | HTML5 |
| Styling | CSS3 |
| Forms | Angular Forms |
| API Communication | Angular HttpClient |
| Package Manager | npm |
| Development Server | Angular CLI |
| Backend Integration | Spring Boot REST API |

## How to Run

### Prerequisites

Install the following:

- Node.js
- npm
- Angular CLI
- Visual Studio Code or another code editor
- Spring Boot backend running locally

### 1. Open the Frontend Directory

Windows Command Prompt / PowerShell:

```cmd
cd D:\Vehicle_Service_Centre_Management_System\vehicle-service-ui
```

### 2. Install Dependencies

Run the following command:

```cmd
npm install
```

This installs the packages required by the Angular application.

### 3. Start the Development Server

Run:

```cmd
ng serve -o
```

The Angular development server starts and automatically opens the application in your browser.

### 4. Open the Application

Frontend URL:

[http://localhost:4200](http://localhost:4200)

The application is available while the Angular development server is running.

## Backend Integration

The frontend communicates with the Spring Boot backend through REST API endpoints.

**Backend Base URL:**

```text
http://localhost:8080
```

Example API endpoints:

| Module | Endpoint |
|---|---|
| Customers | `/api/customers` |
| Vehicles | `/api/vehicles` |
| Service Bookings | `/api/service-bookings` |
| Technicians | `/api/technicians` |
| Job Cards | `/api/job-cards` |

The Angular application uses HTTP requests to perform operations such as retrieving, creating, updating, and deleting records.

The actual API endpoint configuration is maintained in the frontend API service.

## Application Workflow

1. Open the Angular application.
2. Navigate to the required management module.
3. Register or select a customer.
4. Register or select the customer's vehicle.
5. Create a service booking.
6. Manage technician information and assignments.
7. Create and update job cards.
8. Record service activities and monitor service progress.

## Testing

The frontend can be tested by:

- Verifying application startup.
- Checking navigation between modules.
- Testing customer registration and updates.
- Testing vehicle registration.
- Testing service booking forms.
- Testing technician management.
- Testing job card operations.
- Checking form validation.
- Verifying API communication with the backend.
- Checking error messages and displayed records.

## Development Notes

- The frontend runs independently on port `4200`.
- The Spring Boot backend runs on port `8080`.
- MySQL must be running for database-backed operations.
- Start the backend before testing API-dependent frontend features.
- Keep the Angular development server running during development.
- API endpoint configuration should match the backend controller mappings.

## Conclusion

The Angular frontend provides the user interface for the Vehicle Service Centre Job Card Management System. It connects users with the application's backend services through REST APIs and simplifies the management of customers, vehicles, service bookings, technicians, and job cards.

It demonstrates practical frontend development using Angular, TypeScript, component-based architecture, form handling, and backend API integration.

---

**Project:** Vehicle Service Centre Job Card Management System  
**Component:** Frontend Application  
**Framework:** Angular  
**Backend:** Spring Boot REST API  
**Database:** MySQL