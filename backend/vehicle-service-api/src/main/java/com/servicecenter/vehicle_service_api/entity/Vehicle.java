
package com.servicecenter.vehicle_service_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vehicleId;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String registrationNumber;

    @NotBlank
    private String make;

    @NotBlank
    private String model;

    @NotNull
    @Min(1900)
    private Integer year;

    private String fuelType;

    @NotNull
    @Min(0)
    private Integer odometerReading;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    public Vehicle() {}

    public Long getVehicleId() { return vehicleId; }
    public void setVehicleId(Long id) { this.vehicleId = id; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String number) { this.registrationNumber = number; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuel) { this.fuelType = fuel; }

    public Integer getOdometerReading() { return odometerReading; }
    public void setOdometerReading(Integer reading) { this.odometerReading = reading; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}
