package com.example.travel360.service.impl;

import com.example.travel360.dto.request.KPIReportRequest;
import com.example.travel360.dto.response.KPIReportResponse;
import com.example.travel360.entity.KPIReport;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.KPIReportMapper;
import com.example.travel360.repository.KPIReportRepository;
import com.example.travel360.service.KPIReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class KPIReportServiceImpl implements KPIReportService {

    private static final Logger log = LoggerFactory.getLogger(KPIReportServiceImpl.class);
    private final KPIReportRepository repo;

    public KPIReportServiceImpl(KPIReportRepository repo) {
        this.repo = repo;
    }
    @Transactional
    @Override
    public KPIReportResponse create(KPIReportRequest req) {
        KPIReport saved = repo.save(KPIReportMapper.toEntity(req));
        log.info("Created KPI report id={} scope={}", saved.getReportId(), saved.getScope());
        return KPIReportMapper.toResponse(saved);
    }
    @Transactional
    @Override
    public KPIReportResponse update(Long id, KPIReportRequest req) {
        KPIReport k = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("KPIReport", "id", id));
        KPIReportMapper.copyToEntity(req, k);
        KPIReport saved = repo.save(k);
        log.info("Updated KPI report id={}", id);
        return KPIReportMapper.toResponse(saved);
    }

    @Override
    public KPIReportResponse getById(Long id) {
        KPIReport k = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("KPIReport", "id", id));
        return KPIReportMapper.toResponse(k);
    }

    @Override
    public Page<KPIReportResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(KPIReportMapper::toResponse);
    }
    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("KPIReport", "id", id);
        }
        repo.deleteById(id);
        log.info("Deleted KPI report id={}", id);
    }
}
