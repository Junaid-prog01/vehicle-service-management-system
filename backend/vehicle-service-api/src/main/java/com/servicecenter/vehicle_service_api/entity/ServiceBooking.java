
package com.servicecenter.vehicle_service_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "service_bookings")
public class ServiceBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String bookingNumber;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @NotNull
    private LocalDate bookingDate;

    @NotNull
    private LocalDate preferredDate;

    @NotBlank
    private String complaint;

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus = BookingStatus.REQUESTED;

    public ServiceBooking() {}

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long id) { this.bookingId = id; }

    public String getBookingNumber() { return bookingNumber; }
    public void setBookingNumber(String number) { this.bookingNumber = number; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate date) { this.bookingDate = date; }

    public LocalDate getPreferredDate() { return preferredDate; }
    public void setPreferredDate(LocalDate date) { this.preferredDate = date; }

    public String getComplaint() { return complaint; }
    public void setComplaint(String complaint) { this.complaint = complaint; }

    public BookingStatus getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(BookingStatus status) { this.bookingStatus = status; }
}
