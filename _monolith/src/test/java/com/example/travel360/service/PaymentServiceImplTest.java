package com.example.travel360.service;

import com.example.travel360.dto.request.PaymentRequest;
import com.example.travel360.dto.response.PaymentResponse;
import com.example.travel360.entity.Payment;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.repository.InvoiceRepository;
import com.example.travel360.repository.PaymentRepository;
import com.example.travel360.service.impl.PaymentServiceImpl;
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
class PaymentServiceImplTest {

    @Mock private PaymentRepository repo;
    @Mock private InvoiceRepository invoiceRepo;
    @InjectMocks private PaymentServiceImpl service;

    private PaymentRequest req;
    private Payment entity;

    @BeforeEach
    void setUp() {
        req = new PaymentRequest();
        req.setInvoiceId(1L);
        req.setAmount(new BigDecimal("100.00"));
        req.setDate(LocalDate.now());
        req.setMethod(Payment.Method.UPI);
        req.setStatus(Payment.Status.SUCCESS);

        entity = new Payment();
        entity.setPaymentId(1L);
        entity.setInvoiceId(1L);
        entity.setAmount(new BigDecimal("100.00"));
        entity.setDate(LocalDate.now());
        entity.setMethod(Payment.Method.UPI);
        entity.setStatus(Payment.Status.SUCCESS);
    }

    @Test
    void create_success() {
        when(invoiceRepo.existsById(1L)).thenReturn(true);
        when(repo.save(any(Payment.class))).thenReturn(entity);
        PaymentResponse resp = service.create(req);
        assertThat(resp.getPaymentId()).isEqualTo(1L);
        assertThat(resp.getMethod()).isEqualTo(Payment.Method.UPI);
    }

    @Test
    void create_invoiceMissing_throws() {
        when(invoiceRepo.existsById(1L)).thenReturn(false);
        assertThatThrownBy(() -> service.create(req))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void getById_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_notFound_throws() {
        when(repo.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> service.delete(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
