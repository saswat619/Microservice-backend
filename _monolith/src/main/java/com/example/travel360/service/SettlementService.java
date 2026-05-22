package com.example.travel360.service;

import com.example.travel360.dto.response.SettlementResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SettlementService {
    Page<SettlementResponse> getAll(Pageable pageable);
    SettlementResponse markCompleted(Long id);
}

