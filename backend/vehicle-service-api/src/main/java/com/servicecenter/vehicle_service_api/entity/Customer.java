
package com.servicecenter.vehicle_service_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String customerCode;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false)
    private String fullName;

    @NotBlank
    @Column(nullable = false)
    private String phone;

    @Email
    private String email;

    private String address;

    public Customer() {}

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long id) { this.customerId = id; }

    public String getCustomerCode() { return customerCode; }
    public void setCustomerCode(String code) { this.customerCode = code; }

    public String getFullName() { return fullName; }
    public void setFullName(String name) { this.fullName = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
