package com.example.travel360.service.impl;

import com.example.travel360.dto.request.ComplianceReportRequest;
import com.example.travel360.dto.response.ComplianceReportResponse;
import com.example.travel360.entity.ComplianceReport;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.ComplianceReportMapper;
import com.example.travel360.repository.ComplianceReportRepository;
import com.example.travel360.service.ComplianceReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class ComplianceReportServiceImpl implements ComplianceReportService {

    private static final Logger log = LoggerFactory.getLogger(ComplianceReportServiceImpl.class);
    private final ComplianceReportRepository repo;

    public ComplianceReportServiceImpl(ComplianceReportRepository repo) {
        this.repo = repo;
    }
    @Transactional
    @Override
    public ComplianceReportResponse create(ComplianceReportRequest req) {
        ComplianceReport saved = repo.save(ComplianceReportMapper.toEntity(req));
        log.info("Created compliance report id={} scope={}", saved.getReportId(), saved.getScope());
        return ComplianceReportMapper.toResponse(saved);
    }
    @Transactional
    @Override
    public ComplianceReportResponse update(Long id, ComplianceReportRequest req) {
        ComplianceReport c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ComplianceReport", "id", id));
        ComplianceReportMapper.copyToEntity(req, c);
        ComplianceReport saved = repo.save(c);
        log.info("Updated compliance report id={}", id);
        return ComplianceReportMapper.toResponse(saved);
    }

    @Override
    public ComplianceReportResponse getById(Long id) {
        ComplianceReport c = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ComplianceReport", "id", id));
        return ComplianceReportMapper.toResponse(c);
    }

    @Override
    public Page<ComplianceReportResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(ComplianceReportMapper::toResponse);
    }
    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("ComplianceReport", "id", id);
        }
        repo.deleteById(id);
        log.info("Deleted compliance report id={}", id);
    }
}
