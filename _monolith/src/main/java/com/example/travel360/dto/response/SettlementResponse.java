package com.example.travel360.dto.response;

import com.example.travel360.entity.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;

public class SettlementResponse {
    private Long settlementId;
    private Long partnerId;
    private String partnerName;
    private BigDecimal amount;
    private LocalDate date;
    private Settlement.Status status;

    public SettlementResponse() {}

    public SettlementResponse(Long settlementId, Long partnerId, String partnerName, BigDecimal amount, LocalDate date, Settlement.Status status) {
        this.settlementId = settlementId;
        this.partnerId = partnerId;
        this.partnerName = partnerName;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    public Long getSettlementId() { return settlementId; }
    public void setSettlementId(Long settlementId) { this.settlementId = settlementId; }
    public Long getPartnerId() { return partnerId; }
    public void setPartnerId(Long partnerId) { this.partnerId = partnerId; }
    public String getPartnerName() { return partnerName; }
    public void setPartnerName(String partnerName) { this.partnerName = partnerName; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Settlement.Status getStatus() { return status; }
    public void setStatus(Settlement.Status status) { this.status = status; }
}

