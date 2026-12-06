
package com.servicecenter.vehicle_service_api.controller;

import com.servicecenter.vehicle_service_api.entity.*;
import com.servicecenter.vehicle_service_api.service.JobCardService;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/job-cards")
@CrossOrigin(origins = "http://localhost:4200")
public class JobCardController {

    private final JobCardService service;

    public JobCardController(JobCardService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<JobCard> create(
            @Valid @RequestBody JobCard jobCard) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(jobCard));
    }

    @GetMapping
    public List<JobCard> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public JobCard get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public JobCard update(
            @PathVariable Long id,
            @Valid @RequestBody JobCard jobCard) {
        return service.update(id, jobCard);
    }

    @PatchMapping("/{id}/status")
    public JobCard changeStatus(
            @PathVariable Long id,
            @RequestParam JobStatus status) {
        return service.changeStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {
        return service.dashboard();
    }
}
