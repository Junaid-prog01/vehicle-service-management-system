
package com.servicecenter.vehicle_service_api.repository;

import com.servicecenter.vehicle_service_api.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    boolean existsByCustomerCode(String code);

    boolean existsByCustomerCodeAndCustomerIdNot(
            String code, Long id);
}
