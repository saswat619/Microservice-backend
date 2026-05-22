package com.travel360.booking.service;

import com.travel360.booking.dto.InventoryRequest;
import com.travel360.booking.dto.InventoryResponse;
import com.travel360.booking.entity.Inventory;
import com.travel360.booking.repository.InventoryRepository;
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
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    @Transactional
    public InventoryResponse create(InventoryRequest req) {
        Inventory inventory = Inventory.builder()
                .partnerId(req.getPartnerId())
                .itemType(req.getItemType())
                .availableDate(req.getAvailableDate())
                .availability(req.getAvailability())
                .price(req.getPrice())
                .status(req.getAvailability() > 0 ? Inventory.Status.AVAILABLE : Inventory.Status.SOLD_OUT)
                .build();
        Inventory saved = inventoryRepository.save(inventory);
        log.info("Created inventory id={}", saved.getInventoryId());
        return toResponse(saved);
    }

    @Transactional
    public InventoryResponse update(Long id, InventoryRequest req) {
        Inventory inv = getEntity(id);
        inv.setPartnerId(req.getPartnerId());
        inv.setItemType(req.getItemType());
        inv.setAvailableDate(req.getAvailableDate());
        inv.setAvailability(req.getAvailability());
        inv.setPrice(req.getPrice());
        inv.setStatus(req.getAvailability() > 0 ? Inventory.Status.AVAILABLE : Inventory.Status.SOLD_OUT);
        Inventory saved = inventoryRepository.save(inv);
        log.info("Updated inventory id={}", id);
        return toResponse(saved);
    }

    public InventoryResponse getById(Long id) {
        return toResponse(getEntity(id));
    }

    public Page<InventoryResponse> getAll(Pageable pageable) {
        return inventoryRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        if (!inventoryRepository.existsById(id)) throw new IllegalArgumentException("Inventory not found: " + id);
        inventoryRepository.deleteById(id);
        log.info("Deleted inventory id={}", id);
    }

    private Inventory getEntity(Long id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Inventory not found: " + id));
    }

    private InventoryResponse toResponse(Inventory i) {
        return InventoryResponse.builder()
                .inventoryId(i.getInventoryId())
                .partnerId(i.getPartnerId())
                .itemType(i.getItemType())
                .availableDate(i.getAvailableDate())
                .availability(i.getAvailability())
                .price(i.getPrice())
                .status(i.getStatus().name())
                .build();
    }
}
