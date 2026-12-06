# ER Diagram — Vehicle Service Centre Job Card Management System

This document describes the Entity Relationship (ER) Diagram of the Vehicle Service Centre Job Card Management System. It represents the five main database entities, their attributes, primary keys, foreign keys, and relationships.

## 1. Database Entities

The database consists of five main entities:

1. **Customer** – Stores customer personal and contact information.
2. **Vehicle** – Stores registered vehicle details and customer ownership.
3. **ServiceBooking** – Maintains service appointment and customer complaint details.
4. **Technician** – Stores workshop technician information and availability.
5. **JobCard** – Maintains vehicle service work, technician assignment, estimated charges, and job status.

## 2. Entity Relationship Diagram

```mermaid
erDiagram
    CUSTOMER ||--o{ VEHICLE : "owns"
    VEHICLE ||--o{ SERVICE_BOOKING : "has"
    SERVICE_BOOKING ||--o| JOB_CARD : "generates"
    TECHNICIAN ||--o{ JOB_CARD : "assigned to"

    CUSTOMER {
        BIGINT customer_id PK
        VARCHAR customer_code UK
        VARCHAR full_name
        VARCHAR phone
        VARCHAR email
        VARCHAR address
    }

    VEHICLE {
        BIGINT vehicle_id PK
        VARCHAR registration_number UK
        VARCHAR make
        VARCHAR model
        SMALLINT year
        VARCHAR fuel_type
        BIGINT customer_id FK
        INT odometer_reading
    }

    SERVICE_BOOKING {
        BIGINT booking_id PK
        VARCHAR booking_number UK
        BIGINT vehicle_id FK
        DATE booking_date
        DATE preferred_date
        TEXT complaint
        VARCHAR booking_status
    }

    TECHNICIAN {
        BIGINT technician_id PK
        VARCHAR technician_code UK
        VARCHAR full_name
        VARCHAR skill_area
        VARCHAR phone
        VARCHAR availability_status
    }

    JOB_CARD {
        BIGINT job_card_id PK
        VARCHAR job_card_number UK
        BIGINT booking_id FK,UK
        BIGINT technician_id FK
        DATE opened_date
        DATE promised_date
        DECIMAL labour_estimate
        VARCHAR job_status
        TEXT completion_notes
    }
```

## 3. Relationship Description

| Relationship | Cardinality | Description |
|---|---|---|
| Customer – Vehicle | One-to-Many | One customer can own multiple vehicles. |
| Vehicle – ServiceBooking | One-to-Many | One vehicle can have multiple service bookings. |
| ServiceBooking – JobCard | One-to-One (optional) | A booking can generate at most one job card. |
| Technician – JobCard | One-to-Many | One technician can handle multiple job cards. |

## 4. Primary Keys and Foreign Keys

### Primary Keys (PK)

Primary keys uniquely identify records in each entity.

- `customer_id`
- `vehicle_id`
- `booking_id`
- `technician_id`
- `job_card_id`

### Foreign Keys (FK)

Foreign keys establish relationships between entities.

- `vehicles.customer_id` references `customers.customer_id`.
- `service_bookings.vehicle_id` references `vehicles.vehicle_id`.
- `job_cards.booking_id` references `service_bookings.booking_id`.
- `job_cards.technician_id` references `technicians.technician_id`.

### Unique Constraints (UK)

Unique constraints prevent duplicate values in important fields.

- Customer code.
- Vehicle registration number.
- Booking number.
- Technician code.
- Job card number.
- Job card booking ID.

## 5. Database Constraints and Rules

- Every vehicle must belong to an existing customer.
- Every service booking must reference an existing vehicle.
- A job card must reference an existing service booking.
- Each job card must be assigned to an existing technician.
- A service booking can have at most one job card.
- Records referenced by other records cannot be deleted while the relationship exists.
- Estimated labour charges cannot be negative.

## 6. Conclusion

The ER Diagram provides a structured representation of the database design for the Vehicle Service Centre Job Card Management System. It defines the five main entities and their relationships, helping maintain data consistency and supporting the application's customer management, vehicle registration, service booking, technician assignment, and job card operations.
