package com.travel360.user.repository;

import com.travel360.user.entity.Partner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartnerRepository extends JpaRepository<Partner, Long> {
    List<Partner> findByStatus(Partner.Status status);
    Page<Partner> findByPartnerType(Partner.PartnerType type, Pageable pageable);
    boolean existsByContactEmail(String email);
}
