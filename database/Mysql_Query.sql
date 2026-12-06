CREATE DATABASE IF NOT EXISTS vehicle_service_db;
USE vehicle_service_db;

-- 1. CUSTOMER TABLE
CREATE TABLE customers (
    customer_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_code VARCHAR(30) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(120),
    address VARCHAR(255)
);

-- 2. VEHICLE TABLE
-- One customer can own multiple vehicles
CREATE TABLE vehicles (
    vehicle_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    registration_number VARCHAR(20) NOT NULL UNIQUE,
    make VARCHAR(60) NOT NULL,
    model VARCHAR(60) NOT NULL,
    year SMALLINT,
    fuel_type VARCHAR(30),
    customer_id BIGINT NOT NULL,
    odometer_reading INT,

    CONSTRAINT fk_vehicle_customer
    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);

-- 3. SERVICE BOOKING TABLE
-- Each booking belongs to one vehicle
CREATE TABLE service_bookings (
    booking_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_number VARCHAR(30) NOT NULL UNIQUE,
    vehicle_id BIGINT NOT NULL,
    booking_date DATE NOT NULL,
    preferred_date DATE NOT NULL,
    complaint TEXT,
    booking_status VARCHAR(30) NOT NULL DEFAULT 'Pending',

    CONSTRAINT fk_booking_vehicle
    FOREIGN KEY (vehicle_id)
    REFERENCES vehicles(vehicle_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);

-- 4. TECHNICIAN TABLE
-- One technician can handle multiple job cards
CREATE TABLE technicians (
    technician_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    technician_code VARCHAR(30) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    skill_area VARCHAR(100),
    phone VARCHAR(20),
    availability_status VARCHAR(30) DEFAULT 'Available'
);

-- 5. JOB CARD TABLE
-- Each job card belongs to one booking and technician
CREATE TABLE job_cards (
    job_card_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_card_number VARCHAR(30) NOT NULL UNIQUE,
    booking_id BIGINT NOT NULL UNIQUE,
    technician_id BIGINT NOT NULL,
    opened_date DATE NOT NULL,
    promised_date DATE,
    labour_estimate DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    job_status VARCHAR(30) NOT NULL DEFAULT 'Open',
    completion_notes TEXT,

    CONSTRAINT fk_jobcard_booking
    FOREIGN KEY (booking_id)
    REFERENCES service_bookings(booking_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT,

    CONSTRAINT fk_jobcard_technician
    FOREIGN KEY (technician_id)
    REFERENCES technicians(technician_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT,

    CONSTRAINT chk_labour_estimate
    CHECK (labour_estimate >= 0)
);

-- DISPLAY ALL TABLES
SHOW TABLES;

-- CHECK TABLE STRUCTURES
DESCRIBE customers;
DESCRIBE vehicles;
DESCRIBE service_bookings;
DESCRIBE technicians;
DESCRIBE job_cards;
