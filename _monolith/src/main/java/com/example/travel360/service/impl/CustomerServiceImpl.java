package com.example.travel360.service.impl;

import com.example.travel360.dto.request.CustomerRequest;
import com.example.travel360.dto.response.CustomerResponse;
import com.example.travel360.entity.Customer;
import com.example.travel360.entity.User;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.CustomerRepository;
import com.example.travel360.repository.UserRepository;
import com.example.travel360.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional(readOnly = true)
public class CustomerServiceImpl implements CustomerService {

    private static final Logger log = LoggerFactory.getLogger(CustomerServiceImpl.class);
    private final CustomerRepository repo;
    private final UserRepository userRepo;

    public CustomerServiceImpl(CustomerRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    @Transactional
    @Override
    public CustomerResponse create(CustomerRequest req, String agentEmail) {
        User agent = userRepo.findByEmail(agentEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", agentEmail));
        Customer c = new Customer();
        c.setAgent(agent);
        c.setName(req.getName());
        c.setEmail(req.getEmail());
        c.setPhone(req.getPhone());
        c.setCreatedDate(LocalDate.now());
        c = repo.save(c);
        log.info("Created customer id={} for agent={}", c.getCustomerId(), agentEmail);
        return toResponse(c);
    }

    @Transactional
    @Override
    public CustomerResponse update(Long id, CustomerRequest req, String agentEmail) {
        Customer c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        if (!c.getAgent().getEmail().equals(agentEmail)) {
            throw new BadRequestException("You can only update your own customers");
        }
        c.setName(req.getName());
        c.setEmail(req.getEmail());
        c.setPhone(req.getPhone());
        c = repo.save(c);
        log.info("Updated customer id={}", id);
        return toResponse(c);
    }

    @Override
    public CustomerResponse getById(Long id) {
        Customer c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        return toResponse(c);
    }

    @Override
    public Page<CustomerResponse> getAllForAgent(String agentEmail, Pageable pageable) {
        User agent = userRepo.findByEmail(agentEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", agentEmail));
        return repo.findByAgentUserId(agent.getUserId(), pageable).map(this::toResponse);
    }

    @Override
    public Page<CustomerResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    @Override
    public void delete(Long id, String agentEmail) {
        Customer c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        if (!c.getAgent().getEmail().equals(agentEmail)) {
            throw new BadRequestException("You can only delete your own customers");
        }
        repo.delete(c);
        log.info("Deleted customer id={}", id);
    }

    private CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(
                c.getCustomerId(),
                c.getAgent().getUserId(),
                c.getName(),
                c.getEmail(),
                c.getPhone(),
                c.getCreatedDate()
        );
    }
}

