package com.travel360.booking.repository;

import com.travel360.booking.entity.Itinerary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface ItineraryRepository extends JpaRepository<Itinerary, Long> {
    Page<Itinerary> findByCustomerId(Long customerId, Pageable pageable);

    @Query("SELECT i FROM Itinerary i WHERE i.customerId = :customerId " +
           "AND i.status = 'CONFIRMED' AND :date BETWEEN i.startDate AND i.endDate")
    Optional<Itinerary> findActiveForCustomerAndDate(Long customerId, LocalDate date);
}
