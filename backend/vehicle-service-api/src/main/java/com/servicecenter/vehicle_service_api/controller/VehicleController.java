
package com.servicecenter.vehicle_service_api.controller;

import com.servicecenter.vehicle_service_api.entity.Vehicle;
import com.servicecenter.vehicle_service_api.service.VehicleService;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "http://localhost:4200")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Vehicle> create(
            @Valid @RequestBody Vehicle vehicle) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(vehicle));
    }

    @GetMapping
    public List<Vehicle> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Vehicle get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Vehicle update(
            @PathVariable Long id,
            @Valid @RequestBody Vehicle vehicle) {
        return service.update(id, vehicle);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
