package com.example.travel360.service.impl;

import com.example.travel360.dto.response.SettlementResponse;
import com.example.travel360.entity.Settlement;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.SettlementRepository;
import com.example.travel360.service.SettlementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class SettlementServiceImpl implements SettlementService {

    private static final Logger log = LoggerFactory.getLogger(SettlementServiceImpl.class);
    private final SettlementRepository repo;

    public SettlementServiceImpl(SettlementRepository repo) {
        this.repo = repo;
    }

    @Override
    public Page<SettlementResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    @Override
    public SettlementResponse markCompleted(Long id) {
        Settlement s = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Settlement", "id", id));
        if (s.getStatus() != Settlement.Status.PENDING) {
            throw new BadRequestException("Only PENDING settlements can be marked completed (current: " + s.getStatus() + ")");
        }
        s.setStatus(Settlement.Status.COMPLETED);
        s = repo.save(s);
        log.info("Settlement {} marked COMPLETED", id);
        return toResponse(s);
    }

    private SettlementResponse toResponse(Settlement s) {
        return new SettlementResponse(
                s.getSettlementId(),
                s.getPartner().getPartnerId(),
                s.getPartner().getName(),
                s.getAmount(),
                s.getDate(),
                s.getStatus()
        );
    }
}

