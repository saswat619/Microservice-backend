package com.example.travel360.repository;

import com.example.travel360.entity.Itinerary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;

public interface ItineraryRepository extends JpaRepository<Itinerary, Long> {

    @Query("SELECT i FROM Itinerary i WHERE i.customer.userId = :cid " +
           "AND i.status = 'CONFIRMED' " +
           "AND :date BETWEEN i.startDate AND i.endDate")
    Optional<Itinerary> findActiveForCustomerAndDate(@Param("cid") Long cid, @Param("date") LocalDate date);
}
