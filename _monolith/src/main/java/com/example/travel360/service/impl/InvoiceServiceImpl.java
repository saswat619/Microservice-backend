package com.example.travel360.service.impl;

import com.example.travel360.dto.request.InvoiceRequest;
import com.example.travel360.dto.response.InvoiceResponse;
import com.example.travel360.entity.Invoice;
import com.example.travel360.entity.Payment;
import com.example.travel360.entity.Settlement;
import com.example.travel360.exception.BadRequestException;
import com.example.travel360.exception.ResourceNotFoundException;
import com.example.travel360.mapper.InvoiceMapper;
import com.example.travel360.repository.InvoiceRepository;
import com.example.travel360.repository.PaymentRepository;
import com.example.travel360.repository.SettlementRepository;
import com.example.travel360.service.AuditLogService;
import com.example.travel360.service.InvoiceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
@Transactional(readOnly = true)
public class InvoiceServiceImpl implements InvoiceService {

    private static final Logger log = LoggerFactory.getLogger(InvoiceServiceImpl.class);
    private final InvoiceRepository repo;
    private final InvoiceMapper mapper;
    private final PaymentRepository paymentRepo;
    private final SettlementRepository settlementRepo;
    private final AuditLogService auditLogService;

    public InvoiceServiceImpl(InvoiceRepository repo, InvoiceMapper mapper,
                              PaymentRepository paymentRepo, SettlementRepository settlementRepo,
                              AuditLogService auditLogService) {
        this.repo = repo;
        this.mapper = mapper;
        this.paymentRepo = paymentRepo;
        this.settlementRepo = settlementRepo;
        this.auditLogService = auditLogService;
    }

    @Transactional
    @Override
    public InvoiceResponse create(InvoiceRequest req) {
        Invoice saved = repo.save(mapper.toEntity(req));
        log.info("Created invoice id={}", saved.getInvoiceId());
        return mapper.toResponse(saved);
    }

    @Transactional
    @Override
    public InvoiceResponse update(Long id, InvoiceRequest req) {
        Invoice i = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice", "id", id));
        mapper.copyToEntity(req, i);
        Invoice saved = repo.save(i);
        log.info("Updated invoice id={}", id);
        return mapper.toResponse(saved);
    }

    @Override
    public InvoiceResponse getById(Long id) {
        Invoice i = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice", "id", id));
        return mapper.toResponse(i);
    }

    @Override
    public Page<InvoiceResponse> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toResponse);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Invoice", "id", id);
        repo.deleteById(id);
        log.info("Deleted invoice id={}", id);
    }

    @Transactional
    @Override
    public InvoiceResponse markPaid(Long id) {
        Invoice inv = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice", "id", id));
        switch (inv.getStatus()) {
            case PAID -> throw new BadRequestException("Invoice is already paid");
            case REFUNDED -> throw new BadRequestException("Cannot mark a refunded invoice as paid");
            case CANCELLED -> throw new BadRequestException("Cannot mark a cancelled invoice as paid");
            default -> {} // PENDING, OVERDUE — proceed
        }
        inv.setStatus(Invoice.Status.PAID);
        inv = repo.save(inv);

        Payment payment = new Payment();
        payment.setInvoice(inv);
        payment.setAmount(inv.getAmount());
        payment.setDate(LocalDate.now());
        payment.setMethod(Payment.Method.UPI);
        payment.setStatus(Payment.Status.SUCCESS);
        payment = paymentRepo.save(payment);

        // Auto-create Settlement for the partner (90% of invoice amount — 10% platform margin)
        if (inv.getBooking() != null && inv.getBooking().getPartner() != null) {
            Settlement settlement = new Settlement();
            settlement.setPartner(inv.getBooking().getPartner());
            settlement.setAmount(inv.getAmount().multiply(new BigDecimal("0.90")).setScale(2, RoundingMode.HALF_UP));
            settlement.setDate(LocalDate.now());
            settlement.setStatus(Settlement.Status.PENDING);
            settlementRepo.save(settlement);
            log.info("Settlement created for partner {} amount {}", inv.getBooking().getPartner().getPartnerId(), settlement.getAmount());
        }

        log.info("Invoice {} marked PAID, payment {} created", id, payment.getPaymentId());
        auditLogService.log(inv.getBooking().getCustomer().getUserId(), "INVOICE_PAID");
        return mapper.toResponse(inv);
    }
}
