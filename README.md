# Vehicle Service Centre Job Card Management System

The Vehicle Service Centre Job Card Management System is a full-stack web application for managing customers, vehicles, service bookings, technicians, job cards, and vehicle servicing activities. It uses an Angular frontend, a Spring Boot REST API, and a MySQL database.

## Objective

To replace manual service centre record management with a centralized application where service centre staff can register customers and vehicles, schedule service appointments, assign technicians, create job cards, record service tasks, estimate service charges, and monitor service progress.

## Scope

- Five main entities: **Customer, Vehicle, ServiceBooking, Technician, JobCard**.
- Customer registration and vehicle management.
- Service booking and appointment management.
- Technician registration and assignment.
- Job card creation and service status monitoring.
- Service task recording and estimated charge calculation.
- Vehicle service records are maintained through related database entities.
- Out of scope: spare-parts inventory, online payment gateway, insurance claims, GPS tracking, route optimization, and SMS notifications.

## Features

- **Customer Management:** Add, view, edit, search, and manage customer records, including contact information and address.
- **Vehicle Management:** Register vehicles, maintain registration details, associate vehicles with customers, and manage vehicle information.
- **Service Booking:** Create service appointments, select registered vehicles, record customer complaints, and update booking status.
- **Technician Management:** Add and maintain technician details, skill areas, contact information, and availability.
- **Job Card Management:** Create job cards for service bookings, assign technicians, record service dates, maintain job status, and store completion notes.
- **Service Task Management:** Record individual service activities such as engine inspection, oil change, brake inspection, and general servicing.
- **Estimated Charges:** Calculate estimated labour charges based on the service tasks associated with a job card.
- **Status Monitoring:** Track service bookings and job card progress throughout the servicing process.
- **Data Validation:** Validate required fields and input formats in the frontend and backend.
- **Database Relationships:** Maintain relationships between customers, vehicles, bookings, technicians, and job cards using primary and foreign keys.

## Technology

| Layer | Technology |
|---|---|
| Frontend | Angular, TypeScript, HTML5, CSS3 |
| Backend | Java, Spring Boot 3, Spring Data JPA, Hibernate |
| Database | MySQL |
| API | REST API |
| Build Tool | Maven |
| API Testing | Postman |
| Database Tool | MySQL Workbench |

## How to Run

### Prerequisites

Java JDK, Node.js with npm, Angular CLI, and MySQL Server. Maven does not need to be installed separately because the Maven Wrapper is included.

### 1. Database

Create the database in MySQL Workbench or execute:

```sql
CREATE DATABASE vehicle_service_db;
```

Configure the database connection in the backend `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/vehicle_service_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Replace `YOUR_MYSQL_PASSWORD` with your actual MySQL password.

### 2. Backend (port 8080)

Open a terminal in the backend directory:

Windows Command Prompt / PowerShell:

```cmd
cd backend
.\mvnw.cmd spring-boot:run
```

If your backend folder has a different name, run the command from the directory containing `pom.xml`.

Backend URL:

```text
http://localhost:8080
```

### 3. Frontend (port 4200)

Open a new terminal:

```cmd
cd vehicle-service-ui
npm install
ng serve -o
```

Open the application in your browser:

[http://localhost:4200](http://localhost:4200)

## Application Workflow

1. Register a customer.
2. Register the customer's vehicle.
3. Create a service booking.
4. Generate a job card for the booking.
5. Assign a technician.
6. Add the required service tasks.
7. Calculate estimated service charges.
8. Update the service status.
9. Complete the job card and record completion details.

## Testing

- Use Postman to test backend REST API endpoints.
- Verify CRUD operations for the main modules.
- Check database records using MySQL Workbench.
- Verify frontend forms and validation.
- Test communication between Angular, Spring Boot, and MySQL.
- Verify the complete service booking and job card workflow.

## Future Enhancements

- Customer service history.
- Online service appointment booking.
- PDF job card generation.
- Automated email and SMS notifications.
- Advanced dashboard and service reports.
- Role-based authentication and authorization.
- Spare-parts inventory and payment integration.

## Conclusion

The Vehicle Service Centre Job Card Management System provides a centralized platform for organizing vehicle service centre operations. By integrating Angular, Spring Boot, and MySQL, it simplifies customer management, vehicle registration, service booking, technician assignment, and job card tracking. The application demonstrates full-stack web development, REST API integration, database management, and CRUD operations.

---

**Project Title:** Vehicle Service Centre Job Card Management System  
**Project Type:** Full-Stack Web Application