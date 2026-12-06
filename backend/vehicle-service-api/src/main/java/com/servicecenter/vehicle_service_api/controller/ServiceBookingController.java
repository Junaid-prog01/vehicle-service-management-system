
package com.servicecenter.vehicle_service_api.controller;

import com.servicecenter.vehicle_service_api.entity.ServiceBooking;
import com.servicecenter.vehicle_service_api.service.ServiceBookingService;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service-bookings")
@CrossOrigin(origins = "http://localhost:4200")
public class ServiceBookingController {

    private final ServiceBookingService service;

    public ServiceBookingController(ServiceBookingService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ServiceBooking> create(
            @Valid @RequestBody ServiceBooking booking) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(booking));
    }

    @GetMapping
    public List<ServiceBooking> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public ServiceBooking get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public ServiceBooking update(
            @PathVariable Long id,
            @Valid @RequestBody ServiceBooking booking) {
        return service.update(id, booking);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
