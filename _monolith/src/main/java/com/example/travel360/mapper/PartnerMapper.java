package com.example.travel360.mapper;

import com.example.travel360.dto.request.PartnerRequest;
import com.example.travel360.dto.response.PartnerResponse;
import com.example.travel360.entity.Partner;

public final class PartnerMapper {
    private PartnerMapper() {}

    public static Partner toEntity(PartnerRequest r) {
        Partner p = new Partner();
        p.setName(r.getName());
        p.setType(r.getType());
        p.setStatus(r.getStatus());
        return p;
    }

    public static void copyToEntity(PartnerRequest r, Partner p) {
        p.setName(r.getName());
        p.setType(r.getType());
        p.setStatus(r.getStatus());
    }

    public static PartnerResponse toResponse(Partner p) {
        return new PartnerResponse(p.getPartnerId(), p.getName(), p.getType(), p.getStatus());
    }
}
