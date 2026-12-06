\# ER Diagram — Vehicle Service Centre Job Card Management System



This diagram represents the \*\*five main entities\*\* of the Vehicle Service Centre Job Card Management System and their database relationships.



```mermaid

erDiagram

&#x20;   CUSTOMER ||--o{ VEHICLE : "owns"

&#x20;   VEHICLE ||--o{ SERVICE\_BOOKING : "has"

&#x20;   SERVICE\_BOOKING ||--o| JOB\_CARD : "generates"

&#x20;   TECHNICIAN ||--o{ JOB\_CARD : "assigned to"



&#x20;   CUSTOMER {

&#x20;       BIGINT customer\_id PK

&#x20;       VARCHAR customer\_code UK

&#x20;       VARCHAR full\_name

&#x20;       VARCHAR phone

&#x20;       VARCHAR email

&#x20;       VARCHAR address

&#x20;   }



&#x20;   VEHICLE {

&#x20;       BIGINT vehicle\_id PK

&#x20;       VARCHAR registration\_number UK

&#x20;       VARCHAR make

&#x20;       VARCHAR model

&#x20;       SMALLINT year

&#x20;       VARCHAR fuel\_type

&#x20;       BIGINT customer\_id FK

&#x20;       INT odometer\_reading

&#x20;   }



&#x20;   SERVICE\_BOOKING {

&#x20;       BIGINT booking\_id PK

&#x20;       VARCHAR booking\_number UK

&#x20;       BIGINT vehicle\_id FK

&#x20;       DATE booking\_date

&#x20;       DATE preferred\_date

&#x20;       TEXT complaint

&#x20;       VARCHAR booking\_status

&#x20;   }



&#x20;   TECHNICIAN {

&#x20;       BIGINT technician\_id PK

&#x20;       VARCHAR technician\_code UK

&#x20;       VARCHAR full\_name

&#x20;       VARCHAR skill\_area

&#x20;       VARCHAR phone

&#x20;       VARCHAR availability\_status

&#x20;   }



&#x20;   JOB\_CARD {

&#x20;       BIGINT job\_card\_id PK

&#x20;       VARCHAR job\_card\_number UK

&#x20;       BIGINT booking\_id FK,UK

&#x20;       BIGINT technician\_id FK

&#x20;       DATE opened\_date

&#x20;       DATE promised\_date

&#x20;       DECIMAL labour\_estimate

&#x20;       VARCHAR job\_status

&#x20;       TEXT completion\_notes

&#x20;   }

```



\## Relationship and Constraint Notes



\- \*\*Customer 1..\* Vehicle\*\*: One customer can own multiple vehicles. Each vehicle belongs to one customer (`customer\_id` NOT NULL).

\- \*\*Vehicle 1..\* ServiceBooking\*\*: One vehicle can have multiple service bookings. Each booking belongs to one registered vehicle (`vehicle\_id` NOT NULL).

\- \*\*ServiceBooking 0..1 JobCard\*\*: A service booking may generate one job card. A job card belongs to one service booking. The unique constraint on `booking\_id` prevents multiple job cards for the same booking.

\- \*\*Technician 1..\* JobCard\*\*: One technician can be assigned to multiple job cards. Each job card references an assigned technician (`technician\_id` NOT NULL).

\- \*\*Primary Keys (PK)\*\*: Uniquely identify each record in the respective entity.

\- \*\*Foreign Keys (FK)\*\*: Maintain relationships between customers, vehicles, bookings, technicians, and job cards.

\- \*\*Unique Constraints (UK)\*\*: Prevent duplicate customer codes, vehicle registration numbers, booking numbers, technician codes, and job card numbers.



\## Database and Business Rules



\- Each vehicle must be associated with an existing customer.

\- Each service booking must reference an existing vehicle.

\- A job card must reference an existing service booking and technician.

\- A service booking can have at most one job card.

\- Records referenced by other records should not be deleted.

\- Estimated labour charges must not be negative.

\- Job card status should reflect the progress of the vehicle servicing process.

\- Service task entries and their charge calculations should follow the actual service-task implementation.



\## Project Scope Compliance



\- Five main entities: Customer, Vehicle, ServiceBooking, Technician, and JobCard.

\- Customer and vehicle registration.

\- Service appointment management.

\- Technician assignment.

\- Job card creation and status monitoring.

\- Service task recording and estimated charge calculation.

\- No spare-parts inventory, payment gateway, insurance claims, GPS tracking, or route optimization.

