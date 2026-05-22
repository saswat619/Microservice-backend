package com.example.travel360.service;

import com.example.travel360.dto.request.CustomerRequest;
import com.example.travel360.dto.response.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService {
    CustomerResponse create(CustomerRequest req, String agentEmail);
    CustomerResponse update(Long id, CustomerRequest req, String agentEmail);
    CustomerResponse getById(Long id);
    Page<CustomerResponse> getAllForAgent(String agentEmail, Pageable pageable);
    Page<CustomerResponse> getAll(Pageable pageable);
    void delete(Long id, String agentEmail);
}

