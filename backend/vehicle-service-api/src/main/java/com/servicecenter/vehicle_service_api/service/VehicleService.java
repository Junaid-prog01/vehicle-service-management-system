
package com.servicecenter.vehicle_service_api.service;

import com.servicecenter.vehicle_service_api.entity.*;
import com.servicecenter.vehicle_service_api.repository.*;
import com.servicecenter.vehicle_service_api.exception.ApiException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@Transactional
public class VehicleService {

    private final VehicleRepository vehicles;
    private final CustomerRepository customers;
    private final ServiceBookingRepository bookings;

    public VehicleService(VehicleRepository vehicles,
                          CustomerRepository customers,
                          ServiceBookingRepository bookings) {
        this.vehicles = vehicles;
        this.customers = customers;
        this.bookings = bookings;
    }

    public Vehicle create(Vehicle vehicle) {

        if (vehicles.existsByRegistrationNumberIgnoreCase(
                vehicle.getRegistrationNumber())) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Vehicle registration number already exists");
        }

        Customer customer = customers.findById(
                vehicle.getCustomer().getCustomerId())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Customer not found"));

        vehicle.setCustomer(customer);
        vehicle.setVehicleId(null);

        return vehicles.save(vehicle);
    }

    @Transactional(readOnly = true)
    public List<Vehicle> all() {
        return vehicles.findAll();
    }

    @Transactional(readOnly = true)
    public Vehicle get(Long id) {
        return vehicles.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Vehicle not found"));
    }

    public Vehicle update(Long id, Vehicle input) {

        Vehicle vehicle = get(id);

        if (vehicles.existsByRegistrationNumberIgnoreCaseAndVehicleIdNot(
                input.getRegistrationNumber(), id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Vehicle registration number already exists");
        }

        Customer customer = customers.findById(
                input.getCustomer().getCustomerId())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Customer not found"));

        vehicle.setRegistrationNumber(input.getRegistrationNumber());
        vehicle.setMake(input.getMake());
        vehicle.setModel(input.getModel());
        vehicle.setYear(input.getYear());
        vehicle.setFuelType(input.getFuelType());
        vehicle.setOdometerReading(input.getOdometerReading());
        vehicle.setCustomer(customer);

        return vehicles.save(vehicle);
    }

    public void delete(Long id) {

        Vehicle vehicle = get(id);

        if (bookings.existsByVehicleVehicleId(id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Cannot delete vehicle with service bookings");
        }

        vehicles.delete(vehicle);
    }
}
