
package com.servicecenter.vehicle_service_api.repository;

import com.servicecenter.vehicle_service_api.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository
        extends JpaRepository<Vehicle, Long> {

    boolean existsByRegistrationNumberIgnoreCase(String number);

    boolean existsByRegistrationNumberIgnoreCaseAndVehicleIdNot(
            String number, Long id);

    boolean existsByCustomerCustomerId(Long customerId);
}
