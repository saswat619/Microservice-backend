package com.example.travel360.dto.response;

import com.example.travel360.entity.Inventory;
import java.math.BigDecimal;

public class InventoryResponse {
    private Long inventoryId;
    private Long partnerId;
    private String name;
    private BigDecimal price;
    private String details;
    private String itemType;
    private Integer availability;
    private Inventory.Status status;

    public InventoryResponse() {}

    public InventoryResponse(Long inventoryId, Long partnerId, String name, BigDecimal price, String details, String itemType, Integer availability, Inventory.Status status) {
        this.inventoryId = inventoryId;
        this.partnerId = partnerId;
        this.name = name;
        this.price = price;
        this.details = details;
        this.itemType = itemType;
        this.availability = availability;
        this.status = status;
    }

    public Long getInventoryId() { return inventoryId; }
    public void setInventoryId(Long inventoryId) { this.inventoryId = inventoryId; }
    public Long getPartnerId() { return partnerId; }
    public void setPartnerId(Long partnerId) { this.partnerId = partnerId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }
    public Integer getAvailability() { return availability; }
    public void setAvailability(Integer availability) { this.availability = availability; }
    public Inventory.Status getStatus() { return status; }
    public void setStatus(Inventory.Status status) { this.status = status; }
}
