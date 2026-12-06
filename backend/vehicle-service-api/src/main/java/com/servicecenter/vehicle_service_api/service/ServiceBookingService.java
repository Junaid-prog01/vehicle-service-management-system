
package com.servicecenter.vehicle_service_api.service;

import com.servicecenter.vehicle_service_api.entity.*;
import com.servicecenter.vehicle_service_api.repository.*;
import com.servicecenter.vehicle_service_api.exception.ApiException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ServiceBookingService {

    private final ServiceBookingRepository bookings;
    private final VehicleRepository vehicles;
    private final JobCardRepository jobCards;

    public ServiceBookingService(
            ServiceBookingRepository bookings,
            VehicleRepository vehicles,
            JobCardRepository jobCards) {

        this.bookings = bookings;
        this.vehicles = vehicles;
        this.jobCards = jobCards;
    }

    public ServiceBooking create(ServiceBooking booking) {

        if (bookings.existsByBookingNumber(
                booking.getBookingNumber())) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Booking number already exists");
        }

        if (booking.getBookingDate().isAfter(LocalDate.now())) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Booking date cannot be in the future");
        }

        if (booking.getPreferredDate().isBefore(
                booking.getBookingDate())) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Preferred date cannot be before booking date");
        }

        Vehicle vehicle = vehicles.findById(
                booking.getVehicle().getVehicleId())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Vehicle not found"));

        booking.setVehicle(vehicle);
        booking.setBookingId(null);

        if (booking.getBookingStatus() == null) {
            booking.setBookingStatus(BookingStatus.REQUESTED);
        }

        return bookings.save(booking);
    }

    @Transactional(readOnly = true)
    public List<ServiceBooking> all() {
        return bookings.findAll();
    }

    @Transactional(readOnly = true)
    public ServiceBooking get(Long id) {
        return bookings.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Booking not found"));
    }

    public ServiceBooking update(Long id, ServiceBooking input) {

        ServiceBooking booking = get(id);

        if (jobCards.existsByBookingBookingId(id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Cannot edit booking after job card creation");
        }

        if (bookings.existsByBookingNumberAndBookingIdNot(
                input.getBookingNumber(), id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Booking number already exists");
        }

        if (input.getBookingDate().isAfter(LocalDate.now())
                || input.getPreferredDate().isBefore(
                        input.getBookingDate())) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Invalid booking dates");
        }

        Vehicle vehicle = vehicles.findById(
                input.getVehicle().getVehicleId())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Vehicle not found"));

        booking.setBookingNumber(input.getBookingNumber());
        booking.setVehicle(vehicle);
        booking.setBookingDate(input.getBookingDate());
        booking.setPreferredDate(input.getPreferredDate());
        booking.setComplaint(input.getComplaint());
        booking.setBookingStatus(input.getBookingStatus());

        return bookings.save(booking);
    }

    public void delete(Long id) {

        ServiceBooking booking = get(id);

        if (jobCards.existsByBookingBookingId(id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Cannot delete booking linked to a job card");
        }

        bookings.delete(booking);
    }
}
