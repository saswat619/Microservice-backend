package com.example.travel360.mapper;

import com.example.travel360.dto.request.InventoryRequest;
import com.example.travel360.dto.response.InventoryResponse;
import com.example.travel360.entity.Inventory;
import com.example.travel360.entity.Partner;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.PartnerRepository;
import org.springframework.stereotype.Component;

@Component
public class InventoryMapper {

    private final PartnerRepository partnerRepo;

    public InventoryMapper(PartnerRepository partnerRepo) {
        this.partnerRepo = partnerRepo;
    }

    public Inventory toEntity(InventoryRequest r) {
        Inventory i = new Inventory();
        copyToEntity(r, i);
        return i;
    }

    public void copyToEntity(InventoryRequest r, Inventory i) {
        Partner partner = partnerRepo.findById(r.getPartnerId())
                .orElseThrow(() -> new ResourceNotFoundException("Partner", "id", r.getPartnerId()));
        i.setPartner(partner);
        i.setName(r.getName());
        i.setPrice(r.getPrice());
        i.setDetails(r.getDetails());
        i.setItemType(r.getItemType());
        i.setAvailability(r.getAvailability());
        i.setStatus(r.getStatus());
    }

    public InventoryResponse toResponse(Inventory i) {
        return new InventoryResponse(
                i.getInventoryId(),
                i.getPartner().getPartnerId(),
                i.getName(),
                i.getPrice(),
                i.getDetails(),
                i.getItemType(),
                i.getAvailability(),
                i.getStatus()
        );
    }
}
