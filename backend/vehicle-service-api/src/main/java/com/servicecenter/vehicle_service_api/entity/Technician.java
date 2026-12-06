
package com.servicecenter.vehicle_service_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "technicians")
public class Technician {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long technicianId;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String technicianCode;

    @NotBlank
    private String fullName;

    @NotBlank
    private String skillArea;

    @NotBlank
    private String phone;

    @Enumerated(EnumType.STRING)
    private TechnicianAvailability availabilityStatus =
            TechnicianAvailability.AVAILABLE;

    public Technician() {}

    public Long getTechnicianId() { return technicianId; }
    public void setTechnicianId(Long id) { this.technicianId = id; }

    public String getTechnicianCode() { return technicianCode; }
    public void setTechnicianCode(String code) { this.technicianCode = code; }

    public String getFullName() { return fullName; }
    public void setFullName(String name) { this.fullName = name; }

    public String getSkillArea() { return skillArea; }
    public void setSkillArea(String area) { this.skillArea = area; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public TechnicianAvailability getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(TechnicianAvailability status) {
        this.availabilityStatus = status;
    }
}
