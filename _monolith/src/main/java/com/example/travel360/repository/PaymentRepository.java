package com.example.travel360.repository;

import com.example.travel360.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByInvoiceInvoiceId(Long invoiceId);
}
