package com.travel360.booking.service;

import com.travel360.booking.client.NotificationClient;
import com.travel360.booking.dto.BookingRequest;
import com.travel360.booking.dto.BookingResponse;
import com.travel360.booking.entity.Booking;
import com.travel360.booking.repository.BookingRepository;
import com.travel360.booking.repository.InventoryRepository;
import com.travel360.booking.repository.ItineraryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock private BookingRepository bookingRepository;
    @Mock private InventoryRepository inventoryRepository;
    @Mock private ItineraryRepository itineraryRepository;
    @Mock private NotificationClient notificationClient;

    @InjectMocks
    private BookingService bookingService;

    private Booking pendingBooking;

    @BeforeEach
    void setUp() {
        pendingBooking = Booking.builder()
                .bookingId(1L)
                .customerId(10L)
                .partnerId(20L)
                .itemType("HOTEL")
                .date(LocalDate.now().plusDays(5))
                .amount(new BigDecimal("500.00"))
                .status(Booking.Status.PENDING)
                .purpose(Booking.Purpose.BUSINESS)
                .build();
    }

    @Test
    void create_shouldSaveAndReturnBookingResponse() {
        BookingRequest req = new BookingRequest();
        req.setCustomerId(10L);
        req.setPartnerId(20L);
        req.setItemType("FLIGHT");
        req.setDate(LocalDate.now().plusDays(3));
        req.setAmount(new BigDecimal("300.00"));
        req.setPurpose(Booking.Purpose.PERSONAL);

        Booking saved = Booking.builder()
                .bookingId(2L)
                .customerId(10L)
                .partnerId(20L)
                .itemType("FLIGHT")
                .date(req.getDate())
                .amount(new BigDecimal("300.00"))
                .status(Booking.Status.PENDING)
                .purpose(Booking.Purpose.PERSONAL)
                .build();

        when(bookingRepository.save(any(Booking.class))).thenReturn(saved);

        BookingResponse response = bookingService.create(req);

        assertThat(response.getBookingId()).isEqualTo(2L);
        assertThat(response.getStatus()).isEqualTo("PENDING");
        assertThat(response.getItemType()).isEqualTo("FLIGHT");
        verify(bookingRepository).save(any(Booking.class));
    }

    @Test
    void getById_shouldReturnBookingWhenFound() {
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(pendingBooking));

        BookingResponse response = bookingService.getById(1L);

        assertThat(response.getBookingId()).isEqualTo(1L);
        assertThat(response.getCustomerId()).isEqualTo(10L);
    }

    @Test
    void getById_shouldThrowWhenNotFound() {
        when(bookingRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookingService.getById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Booking not found: 99");
    }

    @Test
    void delete_shouldDeleteWhenExists() {
        when(bookingRepository.existsById(1L)).thenReturn(true);

        bookingService.delete(1L);

        verify(bookingRepository).deleteById(1L);
    }

    @Test
    void delete_shouldThrowWhenNotFound() {
        when(bookingRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> bookingService.delete(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Booking not found: 99");
    }

    @Test
    void reject_shouldCancelPendingBooking() {
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(pendingBooking));
        when(bookingRepository.save(any(Booking.class))).thenAnswer(inv -> inv.getArgument(0));

        BookingResponse response = bookingService.reject(1L, "Policy violation");

        assertThat(response.getStatus()).isEqualTo("CANCELLED");
    }

    @Test
    void reject_shouldThrowIfNotPending() {
        pendingBooking.setStatus(Booking.Status.CONFIRMED);
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(pendingBooking));

        assertThatThrownBy(() -> bookingService.reject(1L, "reason"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Only PENDING bookings can be rejected");
    }
}
