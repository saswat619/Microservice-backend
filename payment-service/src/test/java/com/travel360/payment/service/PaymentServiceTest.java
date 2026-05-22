package com.travel360.payment.service;

import com.travel360.payment.client.BookingClient;
import com.travel360.payment.dto.PaymentRequest;
import com.travel360.payment.dto.PaymentResponse;
import com.travel360.payment.entity.Invoice;
import com.travel360.payment.entity.Payment;
import com.travel360.payment.repository.InvoiceRepository;
import com.travel360.payment.repository.PaymentRepository;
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
class PaymentServiceTest {

    @Mock private PaymentRepository paymentRepository;
    @Mock private InvoiceRepository invoiceRepository;
    @Mock private BookingClient bookingClient;

    @InjectMocks
    private PaymentService paymentService;

    private Invoice invoice;
    private Payment payment;

    @BeforeEach
    void setUp() {
        invoice = Invoice.builder()
                .invoiceId(1L)
                .bookingId(100L)
                .amount(new BigDecimal("800.00"))
                .status(Invoice.Status.PENDING)
                .build();

        payment = Payment.builder()
                .paymentId(1L)
                .invoice(invoice)
                .amount(new BigDecimal("800.00"))
                .date(LocalDate.now())
                .method(Payment.Method.CREDIT_CARD)
                .status(Payment.Status.SUCCESS)
                .build();
    }

    @Test
    void create_shouldCreatePaymentForValidInvoice() {
        PaymentRequest req = new PaymentRequest();
        req.setInvoiceId(1L);
        req.setAmount(new BigDecimal("800.00"));
        req.setDate(LocalDate.now());
        req.setMethod(Payment.Method.CREDIT_CARD);

        Payment saved = Payment.builder()
                .paymentId(2L)
                .invoice(invoice)
                .amount(req.getAmount())
                .date(req.getDate())
                .method(Payment.Method.CREDIT_CARD)
                .status(Payment.Status.INITIATED)
                .build();

        when(invoiceRepository.findById(1L)).thenReturn(Optional.of(invoice));
        when(paymentRepository.save(any(Payment.class))).thenReturn(saved);

        PaymentResponse response = paymentService.create(req);

        assertThat(response.getPaymentId()).isEqualTo(2L);
        assertThat(response.getStatus()).isEqualTo("INITIATED");
        verify(paymentRepository).save(any(Payment.class));
    }

    @Test
    void create_shouldThrowIfInvoiceNotFound() {
        PaymentRequest req = new PaymentRequest();
        req.setInvoiceId(99L);

        when(invoiceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> paymentService.create(req))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invoice not found: 99");
    }

    @Test
    void getById_shouldReturnPayment() {
        when(paymentRepository.findById(1L)).thenReturn(Optional.of(payment));

        PaymentResponse response = paymentService.getById(1L);

        assertThat(response.getPaymentId()).isEqualTo(1L);
        assertThat(response.getStatus()).isEqualTo("SUCCESS");
    }

    @Test
    void getById_shouldThrowWhenNotFound() {
        when(paymentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> paymentService.getById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Payment not found: 99");
    }

    @Test
    void delete_shouldDeleteWhenExists() {
        when(paymentRepository.existsById(1L)).thenReturn(true);

        paymentService.delete(1L);

        verify(paymentRepository).deleteById(1L);
    }

    @Test
    void delete_shouldThrowWhenNotFound() {
        when(paymentRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> paymentService.delete(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Payment not found: 99");
    }

    @Test
    void refund_shouldThrowIfPaymentInitiated() {
        payment.setStatus(Payment.Status.INITIATED);
        when(paymentRepository.findById(1L)).thenReturn(Optional.of(payment));

        assertThatThrownBy(() -> paymentService.refund(1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("hasn't completed");
    }

    @Test
    void refund_shouldThrowIfAlreadyRefunded() {
        payment.setStatus(Payment.Status.REFUNDED);
        when(paymentRepository.findById(1L)).thenReturn(Optional.of(payment));

        assertThatThrownBy(() -> paymentService.refund(1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already refunded");
    }
}
