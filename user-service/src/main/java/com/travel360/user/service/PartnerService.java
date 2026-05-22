package com.travel360.user.service;

import com.travel360.user.dto.PartnerRequest;
import com.travel360.user.dto.PartnerResponse;
import com.travel360.user.entity.Partner;
import com.travel360.user.repository.PartnerRepository;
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
public class PartnerService {

    private final PartnerRepository partnerRepository;

    @Transactional
    public PartnerResponse create(PartnerRequest req) {
        if (partnerRepository.existsByContactEmail(req.getContactEmail())) {
            throw new IllegalArgumentException("Contact email already used: " + req.getContactEmail());
        }
        Partner partner = Partner.builder()
                .companyName(req.getCompanyName())
                .partnerType(req.getPartnerType())
                .contactEmail(req.getContactEmail())
                .contactPhone(req.getContactPhone())
                .address(req.getAddress())
                .status(req.getStatus() != null ? req.getStatus() : Partner.Status.ACTIVE)
                .registrationNumber(req.getRegistrationNumber())
                .build();
        Partner saved = partnerRepository.save(partner);
        log.info("Created partner id={}", saved.getPartnerId());
        return toResponse(saved);
    }

    @Transactional
    public PartnerResponse update(Long id, PartnerRequest req) {
        Partner p = partnerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Partner not found: " + id));
        p.setCompanyName(req.getCompanyName());
        p.setPartnerType(req.getPartnerType());
        p.setContactEmail(req.getContactEmail());
        p.setContactPhone(req.getContactPhone());
        p.setAddress(req.getAddress());
        if (req.getStatus() != null) p.setStatus(req.getStatus());
        p.setRegistrationNumber(req.getRegistrationNumber());
        Partner saved = partnerRepository.save(p);
        log.info("Updated partner id={}", id);
        return toResponse(saved);
    }

    public PartnerResponse getById(Long id) {
        return partnerRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Partner not found: " + id));
    }

    public Page<PartnerResponse> getAll(Pageable pageable) {
        return partnerRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!partnerRepository.existsById(id)) throw new IllegalArgumentException("Partner not found: " + id);
        partnerRepository.deleteById(id);
        log.info("Deleted partner id={}", id);
    }

    private PartnerResponse toResponse(Partner p) {
        return PartnerResponse.builder()
                .partnerId(p.getPartnerId())
                .companyName(p.getCompanyName())
                .partnerType(p.getPartnerType().name())
                .contactEmail(p.getContactEmail())
                .contactPhone(p.getContactPhone())
                .address(p.getAddress())
                .status(p.getStatus().name())
                .registrationNumber(p.getRegistrationNumber())
                .build();
    }
}
