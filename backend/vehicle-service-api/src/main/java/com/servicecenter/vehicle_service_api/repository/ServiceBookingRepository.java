
package com.servicecenter.vehicle_service_api.repository;

import com.servicecenter.vehicle_service_api.entity.ServiceBooking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceBookingRepository
        extends JpaRepository<ServiceBooking, Long> {

    boolean existsByBookingNumber(String number);

    boolean existsByBookingNumberAndBookingIdNot(
            String number, Long id);

    boolean existsByVehicleVehicleId(Long vehicleId);
}
