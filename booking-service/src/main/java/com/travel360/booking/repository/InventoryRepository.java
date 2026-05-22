package com.travel360.booking.repository;

import com.travel360.booking.entity.Inventory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    List<Inventory> findByPartnerId(Long partnerId);
    Page<Inventory> findByStatus(Inventory.Status status, Pageable pageable);
    List<Inventory> findByPartnerIdAndItemType(Long partnerId, String itemType);
}
