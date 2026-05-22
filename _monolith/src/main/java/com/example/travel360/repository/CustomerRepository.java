package com.example.travel360.repository;

import com.example.travel360.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Page<Customer> findByAgentUserId(Long agentId, Pageable pageable);
}

