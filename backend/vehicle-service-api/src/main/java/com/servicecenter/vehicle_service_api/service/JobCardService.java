
package com.servicecenter.vehicle_service_api.service;

import com.servicecenter.vehicle_service_api.entity.*;
import com.servicecenter.vehicle_service_api.repository.*;
import com.servicecenter.vehicle_service_api.exception.ApiException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.*;

@Service
@Transactional
public class JobCardService {

    private final JobCardRepository jobCards;
    private final ServiceBookingRepository bookings;
    private final TechnicianRepository technicians;

    public JobCardService(JobCardRepository jobCards,
                          ServiceBookingRepository bookings,
                          TechnicianRepository technicians) {
        this.jobCards = jobCards;
        this.bookings = bookings;
        this.technicians = technicians;
    }

    public JobCard create(JobCard input) {

        if (jobCards.existsByJobCardNumber(
                input.getJobCardNumber())) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Job card number already exists");
        }

        Long bookingId = input.getBooking().getBookingId();

        if (jobCards.existsByBookingBookingId(bookingId)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "This booking already has a job card");
        }

        ServiceBooking booking = bookings.findById(bookingId)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Booking not found"));

        if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Cannot create job card from cancelled booking");
        }

        Technician technician = technicians.findById(
                input.getTechnician().getTechnicianId())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Technician not found"));

        validateJobCard(input);

        if (input.getJobStatus() != null
                && input.getJobStatus() != JobStatus.OPEN) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "New job card must start with OPEN status");
        }

        input.setJobCardId(null);
        input.setBooking(booking);
        input.setTechnician(technician);
        input.setJobStatus(JobStatus.OPEN);

        booking.setBookingStatus(BookingStatus.CONVERTED_TO_JOB_CARD);

        return jobCards.save(input);
    }

    @Transactional(readOnly = true)
    public List<JobCard> all() {
        return jobCards.findAll();
    }

    @Transactional(readOnly = true)
    public JobCard get(Long id) {
        return jobCards.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Job card not found"));
    }

    public JobCard update(Long id, JobCard input) {

        JobCard job = get(id);

        if (job.getJobStatus() == JobStatus.COMPLETED
                || job.getJobStatus() == JobStatus.DELIVERED) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Completed or delivered job cards cannot be edited");
        }

        if (jobCards.existsByJobCardNumberAndJobCardIdNot(
                input.getJobCardNumber(), id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Job card number already exists");
        }

        validateJobCard(input);

        ServiceBooking booking = bookings.findById(
                input.getBooking().getBookingId())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Booking not found"));

        if (!booking.getBookingId().equals(
                job.getBooking().getBookingId())
                && jobCards.existsByBookingBookingId(
                        booking.getBookingId())) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Booking already has another job card");
        }

        Technician technician = technicians.findById(
                input.getTechnician().getTechnicianId())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Technician not found"));

        job.setJobCardNumber(input.getJobCardNumber());
        job.setBooking(booking);
        job.setTechnician(technician);
        job.setOpenedDate(input.getOpenedDate());
        job.setPromisedDate(input.getPromisedDate());
        job.setLabourEstimate(input.getLabourEstimate());
        job.setServiceTaskNotes(input.getServiceTaskNotes());
        job.setCompletionNotes(input.getCompletionNotes());

        return jobCards.save(job);
    }

    public JobCard changeStatus(Long id, JobStatus next) {

        JobCard job = get(id);
        JobStatus current = job.getJobStatus();

        boolean allowed = switch (current) {
            case OPEN ->
                    next == JobStatus.IN_PROGRESS
                    || next == JobStatus.ON_HOLD;

            case IN_PROGRESS ->
                    next == JobStatus.ON_HOLD
                    || next == JobStatus.COMPLETED;

            case ON_HOLD ->
                    next == JobStatus.IN_PROGRESS;

            case COMPLETED ->
                    next == JobStatus.DELIVERED;

            case DELIVERED -> false;
        };

        if (!allowed) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Invalid status transition from "
                    + current + " to " + next);
        }

        job.setJobStatus(next);

        return jobCards.save(job);
    }

    public void delete(Long id) {

        JobCard job = get(id);

        if (job.getJobStatus() == JobStatus.COMPLETED
                || job.getJobStatus() == JobStatus.DELIVERED) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Completed or delivered job cards cannot be deleted");
        }

        jobCards.delete(job);

        job.getBooking().setBookingStatus(BookingStatus.CONFIRMED);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> dashboard() {

        Map<String, Object> result = new LinkedHashMap<>();
        Map<String, Long> counts = new LinkedHashMap<>();

        for (JobStatus status : JobStatus.values()) {
            counts.put(status.name(),
                    jobCards.countByJobStatus(status));
        }

        result.put("jobsByStatus", counts);

        result.put("delayedJobs",
                jobCards.findByPromisedDateBeforeAndJobStatusNotIn(
                        LocalDate.now(),
                        List.of(JobStatus.COMPLETED,
                                JobStatus.DELIVERED)));

        result.put("upcomingJobs",
                jobCards.findByPromisedDateBetween(
                        LocalDate.now(),
                        LocalDate.now().plusDays(7)));

        return result;
    }

    private void validateJobCard(JobCard job) {

        if (job.getOpenedDate() == null
                || job.getPromisedDate() == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Opened date and promised date are required");
        }

        if (job.getPromisedDate().isBefore(job.getOpenedDate())) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Promised date cannot be before opened date");
        }

        if (job.getLabourEstimate() == null
                || job.getLabourEstimate().compareTo(
                        BigDecimal.ZERO) < 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Labour estimate cannot be negative");
        }
    }
}
