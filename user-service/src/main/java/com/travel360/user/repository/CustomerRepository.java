package com.travel360.user.repository;

import com.travel360.user.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByUserUserId(Long userId);
    Page<Customer> findByCustomerType(Customer.CustomerType type, Pageable pageable);
}
