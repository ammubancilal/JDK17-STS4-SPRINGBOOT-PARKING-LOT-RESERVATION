package com.valcare.parkinglot.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SlotResponse {
	@NotNull
    private Long slotId;

    @NotNull(message = "Floor ID is required")
    private Long floorId;

    @NotBlank(message = "Slot number is required")
    private String slotNumber;

    @NotBlank(message = "Vehicle type is required")
    private String slotVehicleType;

    @NotNull
    private Boolean slotIsActive;

    private LocalDateTime slotCreatedAt;

    @NotNull(message = "Rate per hour is required")
    private BigDecimal ratePerHour;
    
    
    
    // Constructors
    public SlotResponse() {
    }

    public SlotResponse(Long slotId, Long floorId, String slotNumber, String slotVehicleType,
                        Boolean slotIsActive, LocalDateTime slotCreatedAt, BigDecimal ratePerHour) {
        this.slotId = slotId;
        this.floorId = floorId;
        this.slotNumber = slotNumber;
        this.slotVehicleType = slotVehicleType;
        this.slotIsActive = slotIsActive;
        this.slotCreatedAt = slotCreatedAt;
        this.ratePerHour = ratePerHour;
    }
    
    //Getters and setters
	public Long getSlotId() {
		return slotId;
	}

	public void setSlotId(Long slotId) {
		this.slotId = slotId;
	}

	public Long getFloorId() {
		return floorId;
	}

	public void setFloorId(Long floorId) {
		this.floorId = floorId;
	}

	public String getSlotNumber() {
		return slotNumber;
	}

	public void setSlotNumber(String slotNumber) {
		this.slotNumber = slotNumber;
	}

	public String getSlotVehicleType() {
		return slotVehicleType;
	}

	public void setSlotVehicleType(String slotVehicleType) {
		this.slotVehicleType = slotVehicleType;
	}

	public Boolean getSlotIsActive() {
		return slotIsActive;
	}

	public void setSlotIsActive(Boolean slotIsActive) {
		this.slotIsActive = slotIsActive;
	}

	public LocalDateTime getSlotCreatedAt() {
		return slotCreatedAt;
	}

	public void setSlotCreatedAt(LocalDateTime slotCreatedAt) {
		this.slotCreatedAt = slotCreatedAt;
	}

	public BigDecimal getRatePerHour() {
		return ratePerHour;
	}

	public void setRatePerHour(BigDecimal ratePerHour) {
		this.ratePerHour = ratePerHour;
	}


}
