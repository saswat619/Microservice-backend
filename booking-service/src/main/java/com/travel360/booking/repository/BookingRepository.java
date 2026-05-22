package com.travel360.booking.repository;

import com.travel360.booking.entity.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Page<Booking> findByCustomerId(Long customerId, Pageable pageable);
    List<Booking> findByStatus(Booking.Status status);
    Page<Booking> findByPartnerId(Long partnerId, Pageable pageable);
}
