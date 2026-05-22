package com.example.travel360.service.impl;

import com.example.travel360.dto.request.InventoryRequest;
import com.example.travel360.dto.response.InventoryResponse;
import com.example.travel360.entity.Inventory;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.InventoryMapper;
import com.example.travel360.repository.InventoryRepository;
import com.example.travel360.service.InventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class InventoryServiceImpl implements InventoryService {

    private static final Logger log = LoggerFactory.getLogger(InventoryServiceImpl.class);
    private final InventoryRepository repo;
    private final InventoryMapper mapper;

    public InventoryServiceImpl(InventoryRepository repo, InventoryMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }
    @Transactional
    @Override
    public InventoryResponse create(InventoryRequest req) {
        Inventory saved = repo.save(mapper.toEntity(req));
        log.info("Created inventory id={}", saved.getInventoryId());
        return mapper.toResponse(saved);
    }
    @Transactional
    @Override
    public InventoryResponse update(Long id, InventoryRequest req) {
        Inventory i = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory", "id", id));
        mapper.copyToEntity(req, i);
        Inventory saved = repo.save(i);
        log.info("Updated inventory id={}", id);
        return mapper.toResponse(saved);
    }

    @Override
    public InventoryResponse getById(Long id) {
        Inventory i = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory", "id", id));
        return mapper.toResponse(i);
    }

    @Override
    public Page<InventoryResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toResponse);
    }
    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Inventory", "id", id);
        repo.deleteById(id);
        log.info("Deleted inventory id={}", id);
    }
}
