
package com.servicecenter.vehicle_service_api.service;

import com.servicecenter.vehicle_service_api.entity.Customer;
import com.servicecenter.vehicle_service_api.repository.*;
import com.servicecenter.vehicle_service_api.exception.ApiException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customers;
    private final VehicleRepository vehicles;

    public CustomerService(CustomerRepository customers,
                           VehicleRepository vehicles) {
        this.customers = customers;
        this.vehicles = vehicles;
    }

    public Customer create(Customer customer) {

        if (customers.existsByCustomerCode(customer.getCustomerCode())) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Customer code already exists");
        }

        customer.setCustomerId(null);
        return customers.save(customer);
    }

    @Transactional(readOnly = true)
    public List<Customer> all() {
        return customers.findAll();
    }

    @Transactional(readOnly = true)
    public Customer get(Long id) {
        return customers.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND, "Customer not found"));
    }

    public Customer update(Long id, Customer input) {

        Customer customer = get(id);

        if (customers.existsByCustomerCodeAndCustomerIdNot(
                input.getCustomerCode(), id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Customer code already exists");
        }

        customer.setCustomerCode(input.getCustomerCode());
        customer.setFullName(input.getFullName());
        customer.setPhone(input.getPhone());
        customer.setEmail(input.getEmail());
        customer.setAddress(input.getAddress());

        return customers.save(customer);
    }

    public void delete(Long id) {

        Customer customer = get(id);

        if (vehicles.existsByCustomerCustomerId(id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "Cannot delete customer with registered vehicles");
        }

        customers.delete(customer);
    }
}
