package com.travel360.payment.service;

import com.travel360.payment.dto.SettlementRequest;
import com.travel360.payment.dto.SettlementResponse;
import com.travel360.payment.entity.Settlement;
import com.travel360.payment.repository.SettlementRepository;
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
public class SettlementService {

    private final SettlementRepository settlementRepository;

    @Transactional
    public SettlementResponse create(SettlementRequest req) {
        Settlement settlement = Settlement.builder()
                .partnerId(req.getPartnerId())
                .amount(req.getAmount())
                .settlementDate(req.getSettlementDate())
                .status(Settlement.Status.PENDING)
                .remarks(req.getRemarks())
                .build();
        Settlement saved = settlementRepository.save(settlement);
        log.info("Created settlement id={}", saved.getSettlementId());
        return toResponse(saved);
    }

    @Transactional
    public SettlementResponse update(Long id, SettlementRequest req) {
        Settlement s = getEntity(id);
        s.setPartnerId(req.getPartnerId());
        s.setAmount(req.getAmount());
        s.setSettlementDate(req.getSettlementDate());
        s.setRemarks(req.getRemarks());
        Settlement saved = settlementRepository.save(s);
        log.info("Updated settlement id={}", id);
        return toResponse(saved);
    }

    public SettlementResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<SettlementResponse> getAll(Pageable pageable) {
        return settlementRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!settlementRepository.existsById(id)) throw new IllegalArgumentException("Settlement not found: " + id);
        settlementRepository.deleteById(id);
        log.info("Deleted settlement id={}", id);
    }

    private Settlement getEntity(Long id) {
        return settlementRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Settlement not found: " + id));
    }

    private SettlementResponse toResponse(Settlement s) {
        return SettlementResponse.builder()
                .settlementId(s.getSettlementId())
                .partnerId(s.getPartnerId())
                .amount(s.getAmount())
                .settlementDate(s.getSettlementDate())
                .status(s.getStatus().name())
                .remarks(s.getRemarks())
                .build();
    }
}
