
package com.servicecenter.vehicle_service_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "job_cards")
public class JobCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobCardId;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String jobCardNumber;

    @NotNull
    @OneToOne
    @JoinColumn(name = "booking_id", nullable = false, unique = true)
    private ServiceBooking booking;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "technician_id", nullable = false)
    private Technician technician;

    @NotNull
    private LocalDate openedDate;

    @NotNull
    private LocalDate promisedDate;

    @NotNull
    @DecimalMin("0.00")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal labourEstimate;

    @Enumerated(EnumType.STRING)
    private JobStatus jobStatus = JobStatus.OPEN;

    // Service task details are stored here to maintain five entities.
    @Column(length = 4000)
    private String serviceTaskNotes;

    @Column(length = 2000)
    private String completionNotes;

    public JobCard() {}

    public Long getJobCardId() { return jobCardId; }
    public void setJobCardId(Long id) { this.jobCardId = id; }

    public String getJobCardNumber() { return jobCardNumber; }
    public void setJobCardNumber(String number) { this.jobCardNumber = number; }

    public ServiceBooking getBooking() { return booking; }
    public void setBooking(ServiceBooking booking) { this.booking = booking; }

    public Technician getTechnician() { return technician; }
    public void setTechnician(Technician technician) { this.technician = technician; }

    public LocalDate getOpenedDate() { return openedDate; }
    public void setOpenedDate(LocalDate date) { this.openedDate = date; }

    public LocalDate getPromisedDate() { return promisedDate; }
    public void setPromisedDate(LocalDate date) { this.promisedDate = date; }

    public BigDecimal getLabourEstimate() { return labourEstimate; }
    public void setLabourEstimate(BigDecimal estimate) { this.labourEstimate = estimate; }

    public JobStatus getJobStatus() { return jobStatus; }
    public void setJobStatus(JobStatus status) { this.jobStatus = status; }

    public String getServiceTaskNotes() { return serviceTaskNotes; }
    public void setServiceTaskNotes(String notes) { this.serviceTaskNotes = notes; }

    public String getCompletionNotes() { return completionNotes; }
    public void setCompletionNotes(String notes) { this.completionNotes = notes; }
}
