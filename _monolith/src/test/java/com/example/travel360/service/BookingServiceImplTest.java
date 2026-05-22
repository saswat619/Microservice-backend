package com.example.travel360.service;

import com.example.travel360.dto.request.BookingRequest;
import com.example.travel360.dto.response.BookingResponse;
import com.example.travel360.entity.Booking;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.BookingRepository;
import com.example.travel360.service.impl.BookingServiceImpl;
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
class BookingServiceImplTest {

    @Mock private BookingRepository repo;
    @InjectMocks private BookingServiceImpl service;

    private BookingRequest req;
    private Booking entity;

    @BeforeEach
    void setUp() {
        req = new BookingRequest();
        req.setCustomerId(10L);
        req.setPartnerId(20L);
        req.setItemType("FLIGHT");
        req.setDate(LocalDate.now());
        req.setStatus(Booking.Status.PENDING);
        req.setAmount(new BigDecimal("499.99"));

        entity = new Booking();
        entity.setBookingId(1L);
        entity.setCustomerId(10L);
        entity.setPartnerId(20L);
        entity.setItemType("FLIGHT");
        entity.setDate(LocalDate.now());
        entity.setStatus(Booking.Status.PENDING);
        entity.setAmount(new BigDecimal("499.99"));
    }

    @Test
    void create_success() {
        when(repo.save(any(Booking.class))).thenReturn(entity);
        BookingResponse resp = service.create(req);
        assertThat(resp.getBookingId()).isEqualTo(1L);
        assertThat(resp.getAmount()).isEqualByComparingTo("499.99");
    }

    @Test
    void update_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.update(99L, req))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_success() {
        when(repo.existsById(1L)).thenReturn(true);
        service.delete(1L);
        verify(repo).deleteById(1L);
    }

    @Test
    void delete_notFound_throws() {
        when(repo.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> service.delete(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
