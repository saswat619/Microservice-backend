package com.example.travel360.service.impl;

import com.example.travel360.dto.request.PartnerRequest;
import com.example.travel360.dto.response.PartnerResponse;
import com.example.travel360.entity.Partner;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.PartnerMapper;
import com.example.travel360.repository.PartnerRepository;
import com.example.travel360.service.PartnerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class PartnerServiceImpl implements PartnerService {

    private static final Logger log = LoggerFactory.getLogger(PartnerServiceImpl.class);
    private final PartnerRepository repo;

    public PartnerServiceImpl(PartnerRepository repo) {
        this.repo = repo;
    }
    @Transactional
    @Override
    public PartnerResponse create(PartnerRequest req) {
        Partner saved = repo.save(PartnerMapper.toEntity(req));
        log.info("Created partner id={} name={}", saved.getPartnerId(), saved.getName());
        return PartnerMapper.toResponse(saved);
    }
    @Transactional
    @Override
    public PartnerResponse update(Long id, PartnerRequest req) {
        Partner p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Partner", "id", id));
        PartnerMapper.copyToEntity(req, p);
        Partner saved = repo.save(p);
        log.info("Updated partner id={}", id);
        return PartnerMapper.toResponse(saved);
    }

    @Override
    public PartnerResponse getById(Long id) {
        Partner p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Partner", "id", id));
        return PartnerMapper.toResponse(p);
    }

    @Override
    public Page<PartnerResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(PartnerMapper::toResponse);
    }
    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Partner", "id", id);
        }
        repo.deleteById(id);
        log.info("Deleted partner id={}", id);
    }
}
