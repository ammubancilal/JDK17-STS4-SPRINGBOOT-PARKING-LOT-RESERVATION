package com.valcare.parkinglot.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class SlotRequest {

    @NotNull(message = "Floor ID is required")
    private Long floorId;

    @NotBlank(message = "Slot number is required")
    private String slotNumber;

    @NotBlank(message = "Vehicle type is required")
    private String slotVehicleType;

    @NotNull(message = "Rate per hour is required")
    @Positive(message = "Rate per hour must be positive")
    private BigDecimal ratePerHour;
    
    
    @NotNull(message = "Slot active status is required")
    private Boolean slotIsActive = true; // default

    // Getters and Setters
    public Long getFloorId() { return floorId; }
    public void setFloorId(Long floorId) { this.floorId = floorId; }
    public String getSlotNumber() { return slotNumber; }
    public void setSlotNumber(String slotNumber) { this.slotNumber = slotNumber; }
    public String getSlotVehicleType() { return slotVehicleType; }
    public void setSlotVehicleType(String slotVehicleType) { this.slotVehicleType = slotVehicleType; }
    public BigDecimal getRatePerHour() { return ratePerHour; }
    public void setRatePerHour(BigDecimal ratePerHour) { this.ratePerHour = ratePerHour; }
    public Boolean getSlotIsActive() { return slotIsActive; }
    public void setSlotIsActive(Boolean slotIsActive) { this.slotIsActive = slotIsActive; }
}
