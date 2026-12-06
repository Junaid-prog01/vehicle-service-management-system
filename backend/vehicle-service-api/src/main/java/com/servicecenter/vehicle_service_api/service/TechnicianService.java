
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
public class TechnicianService {

    private final TechnicianRepository technicians;
    private final JobCardRepository jobCards;

    public TechnicianService(TechnicianRepository technicians,
                             JobCardRepository jobCards) {
        this.technicians = technicians;
        this.jobCards = jobCards;
    }

    public Technician create(Technician technician) {

        if (technicians.existsByTechnicianCode(
                technician.getTechnicianCode())) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Technician code already exists");
        }

        technician.setTechnicianId(null);

        if (technician.getAvailabilityStatus() == null) {
            technician.setAvailabilityStatus(
                    TechnicianAvailability.AVAILABLE);
        }

        return technicians.save(technician);
    }

    @Transactional(readOnly = true)
    public List<Technician> all() {
        return technicians.findAll();
    }

    @Transactional(readOnly = true)
    public Technician get(Long id) {
        return technicians.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Technician not found"));
    }

    public Technician update(Long id, Technician input) {

        Technician technician = get(id);

        if (technicians.existsByTechnicianCodeAndTechnicianIdNot(
                input.getTechnicianCode(), id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Technician code already exists");
        }

        technician.setTechnicianCode(input.getTechnicianCode());
        technician.setFullName(input.getFullName());
        technician.setSkillArea(input.getSkillArea());
        technician.setPhone(input.getPhone());
        technician.setAvailabilityStatus(input.getAvailabilityStatus());

        return technicians.save(technician);
    }

    public void delete(Long id) {

        Technician technician = get(id);

        if (jobCards.existsByTechnicianTechnicianId(id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Technician has job cards; mark inactive instead");
        }

        technicians.delete(technician);
    }
}
