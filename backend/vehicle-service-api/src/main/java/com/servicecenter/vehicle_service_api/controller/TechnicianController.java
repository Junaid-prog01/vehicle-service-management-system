
package com.servicecenter.vehicle_service_api.controller;

import com.servicecenter.vehicle_service_api.entity.Technician;
import com.servicecenter.vehicle_service_api.service.TechnicianService;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/technicians")
@CrossOrigin(origins = "http://localhost:4200")
public class TechnicianController {

    private final TechnicianService service;

    public TechnicianController(TechnicianService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Technician> create(
            @Valid @RequestBody Technician technician) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(technician));
    }

    @GetMapping
    public List<Technician> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Technician get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Technician update(
            @PathVariable Long id,
            @Valid @RequestBody Technician technician) {
        return service.update(id, technician);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
