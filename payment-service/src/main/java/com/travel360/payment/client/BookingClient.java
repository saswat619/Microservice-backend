package com.travel360.payment.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "booking-service", fallback = BookingClient.BookingClientFallback.class)
public interface BookingClient {

    @PostMapping("/api/v1/bookings/{id}/cancel")
    void cancelBooking(@PathVariable("id") Long bookingId);

    @Slf4j
    @org.springframework.stereotype.Component
    class BookingClientFallback implements BookingClient {
        @Override
        public void cancelBooking(Long bookingId) {
            log.warn("Booking service unavailable. Booking {} cancellation will be processed later.", bookingId);
        }
    }
}
