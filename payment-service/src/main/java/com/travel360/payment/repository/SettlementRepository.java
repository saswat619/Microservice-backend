package com.travel360.payment.repository;

import com.travel360.payment.entity.Settlement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SettlementRepository extends JpaRepository<Settlement, Long> {
    List<Settlement> findByPartnerId(Long partnerId);
    List<Settlement> findByStatus(Settlement.Status status);
}
