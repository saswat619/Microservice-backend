package com.example.travel360.service.impl;

import com.example.travel360.dto.request.ReservationRequest;
import com.example.travel360.dto.response.ReservationResponse;
import com.example.travel360.entity.Reservation;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.ReservationMapper;
import com.example.travel360.repository.ReservationRepository;
import com.example.travel360.service.ReservationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class ReservationServiceImpl implements ReservationService {

    private static final Logger log = LoggerFactory.getLogger(ReservationServiceImpl.class);
    private final ReservationRepository repo;
    private final ReservationMapper mapper;

    public ReservationServiceImpl(ReservationRepository repo, ReservationMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }
    @Transactional
    @Override
    public ReservationResponse create(ReservationRequest req) {
        validate(req);
        Reservation saved = repo.save(mapper.toEntity(req));
        log.info("Created reservation id={}", saved.getReservationId());
        return mapper.toResponse(saved);
    }
    @Transactional
    @Override
    public ReservationResponse update(Long id, ReservationRequest req) {
        validate(req);
        Reservation r = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        mapper.copyToEntity(req, r);
        Reservation saved = repo.save(r);
        log.info("Updated reservation id={}", id);
        return mapper.toResponse(saved);
    }

    @Override
    public ReservationResponse getById(Long id) {
        Reservation r = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        return mapper.toResponse(r);
    }

    @Override
    public Page<ReservationResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toResponse);
    }
    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Reservation", "id", id);
        repo.deleteById(id);
        log.info("Deleted reservation id={}", id);
    }

    private void validate(ReservationRequest req) {
        if (req.getEndDate().isBefore(req.getStartDate())) {
            throw new BadRequestException("endDate cannot be before startDate");
        }
    }
}
