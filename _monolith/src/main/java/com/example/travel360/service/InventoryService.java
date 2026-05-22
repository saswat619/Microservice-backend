package com.example.travel360.service;

import com.example.travel360.dto.request.InventoryRequest;
import com.example.travel360.dto.response.InventoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InventoryService {
    InventoryResponse create(InventoryRequest request);
    InventoryResponse update(Long id, InventoryRequest request);
    InventoryResponse getById(Long id);
    Page<InventoryResponse> getAll(Pageable pageable);
    void delete(Long id);
}
