package com.example.travel360.service.impl;

import com.example.travel360.dto.request.ItineraryRequest;
import com.example.travel360.dto.response.ItineraryResponse;
import com.example.travel360.entity.Itinerary;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.ItineraryMapper;
import com.example.travel360.repository.ItineraryRepository;
import com.example.travel360.service.ItineraryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional(readOnly = true)
public class ItineraryServiceImpl implements ItineraryService {

    private static final Logger log = LoggerFactory.getLogger(ItineraryServiceImpl.class);
    private final ItineraryRepository repo;
    private final ItineraryMapper mapper;

    public ItineraryServiceImpl(ItineraryRepository repo, ItineraryMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }
    @Transactional
    @Override
    public ItineraryResponse create(ItineraryRequest req) {
        validate(req);
        Itinerary saved = repo.save(mapper.toEntity(req));
        log.info("Created itinerary id={}", saved.getItineraryId());
        return mapper.toResponse(saved);
    }
    @Transactional
    @Override
    public ItineraryResponse update(Long id, ItineraryRequest req) {
        validate(req);
        Itinerary i = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Itinerary", "id", id));
        mapper.copyToEntity(req, i);
        Itinerary saved = repo.save(i);
        log.info("Updated itinerary id={}", id);
        return mapper.toResponse(saved);
    }

    @Override
    public ItineraryResponse getById(Long id) {
        Itinerary i = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Itinerary", "id", id));
        return mapper.toResponse(i);
    }

    @Override
    public Page<ItineraryResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toResponse);
    }
    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Itinerary", "id", id);
        repo.deleteById(id);
        log.info("Deleted itinerary id={}", id);
    }

    private void validate(ItineraryRequest req) {
        if (req.getEndDate().isBefore(req.getStartDate())) {
            throw new BadRequestException("endDate cannot be before startDate");
        }
    }
}
