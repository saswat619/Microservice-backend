package com.example.travel360.dto.request;

import com.example.travel360.entity.Inventory;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class InventoryRequest {

    @NotNull(message = "partnerId is required")
    private Long partnerId;

    @NotBlank(message = "name is required")
    @Size(max = 200)
    private String name;

    @NotNull @Positive
    private BigDecimal price;

    private String details;

    @NotBlank(message = "itemType is required")
    @Size(max = 50)
    private String itemType;

    @NotNull
    @Min(value = 0, message = "availability cannot be negative")
    private Integer availability;

    @NotNull(message = "status is required")
    private Inventory.Status status;

    public InventoryRequest() {}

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
