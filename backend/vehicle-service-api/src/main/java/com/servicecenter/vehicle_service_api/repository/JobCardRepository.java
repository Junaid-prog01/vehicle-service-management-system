
package com.servicecenter.vehicle_service_api.repository;

import com.servicecenter.vehicle_service_api.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface JobCardRepository
        extends JpaRepository<JobCard, Long> {

    boolean existsByBookingBookingId(Long bookingId);

    boolean existsByJobCardNumber(String number);

    boolean existsByJobCardNumberAndJobCardIdNot(
            String number, Long id);

    boolean existsByTechnicianTechnicianId(Long technicianId);

    long countByJobStatus(JobStatus status);

    List<JobCard> findByPromisedDateBeforeAndJobStatusNotIn(
            LocalDate date, List<JobStatus> statuses);

    List<JobCard> findByPromisedDateBetween(
            LocalDate start, LocalDate end);
}
