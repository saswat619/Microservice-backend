package com.example.travel360.entity;

import jakarta.persistence.*;
import jakarta.persistence.Version;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking extends AuditableEntity {

    public enum Status { PENDING, CONFIRMED, CANCELLED, COMPLETED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id", nullable = false)
    private Partner partner;

    @Column(nullable = false, length = 50)
    private String itemType;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Status status;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BookingPurpose purpose = BookingPurpose.PERSONAL;

    @Column(length = 100)
    private String bookingCompany;

    @Column(name = "agent_customer_id")
    private Long agentCustomerId;

    @Version
    private Long version;

    public Booking() {}

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
    public Partner getPartner() { return partner; }
    public void setPartner(Partner partner) { this.partner = partner; }
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public BookingPurpose getPurpose() { return purpose; }
    public void setPurpose(BookingPurpose purpose) { this.purpose = purpose; }
    public String getBookingCompany() { return bookingCompany; }
    public void setBookingCompany(String bookingCompany) { this.bookingCompany = bookingCompany; }
    public Long getAgentCustomerId() { return agentCustomerId; }
    public void setAgentCustomerId(Long agentCustomerId) { this.agentCustomerId = agentCustomerId; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
