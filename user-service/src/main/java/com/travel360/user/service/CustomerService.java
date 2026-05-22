package com.travel360.user.service;

import com.travel360.user.dto.CustomerRequest;
import com.travel360.user.dto.CustomerResponse;
import com.travel360.user.entity.Customer;
import com.travel360.user.entity.User;
import com.travel360.user.repository.CustomerRepository;
import com.travel360.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    @Transactional
    public CustomerResponse create(CustomerRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + req.getUserId()));
        Customer customer = Customer.builder()
                .user(user)
                .customerType(req.getCustomerType())
                .contactName(req.getContactName())
                .contactEmail(req.getContactEmail())
                .contactPhone(req.getContactPhone())
                .address(req.getAddress())
                .loyaltyPoints(req.getLoyaltyPoints() != null ? req.getLoyaltyPoints() : 0)
                .build();
        Customer saved = customerRepository.save(customer);
        log.info("Created customer id={}", saved.getCustomerId());
        return toResponse(saved);
    }

    @Transactional
    public CustomerResponse update(Long id, CustomerRequest req) {
        Customer c = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + id));
        c.setCustomerType(req.getCustomerType());
        c.setContactName(req.getContactName());
        c.setContactEmail(req.getContactEmail());
        c.setContactPhone(req.getContactPhone());
        c.setAddress(req.getAddress());
        if (req.getLoyaltyPoints() != null) c.setLoyaltyPoints(req.getLoyaltyPoints());
        Customer saved = customerRepository.save(c);
        log.info("Updated customer id={}", id);
        return toResponse(saved);
    }

    public CustomerResponse getById(Long id) {
        return customerRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + id));
    }

    public Page<CustomerResponse> getAll(Pageable pageable) {
        return customerRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!customerRepository.existsById(id)) throw new IllegalArgumentException("Customer not found: " + id);
        customerRepository.deleteById(id);
        log.info("Deleted customer id={}", id);
    }

    private CustomerResponse toResponse(Customer c) {
        return CustomerResponse.builder()
                .customerId(c.getCustomerId())
                .userId(c.getUser().getUserId())
                .customerType(c.getCustomerType().name())
                .contactName(c.getContactName())
                .contactEmail(c.getContactEmail())
                .contactPhone(c.getContactPhone())
                .address(c.getAddress())
                .loyaltyPoints(c.getLoyaltyPoints())
                .build();
    }
}
