
package com.servicecenter.vehicle_service_api.repository;

import com.servicecenter.vehicle_service_api.entity.Technician;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TechnicianRepository
        extends JpaRepository<Technician, Long> {

    boolean existsByTechnicianCode(String code);

    boolean existsByTechnicianCodeAndTechnicianIdNot(
            String code, Long id);
}
