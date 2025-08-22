package com.valcare.parkinglot.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "slots")
public class Slot {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "slot_id")
	private Long slotId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "floor_id")
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	private Floor floor; // floor_id is a foreign key

	@Column(name = "slot_number", length = 20, nullable = false)
	private String slotNumber;

	@Column(name = "slot_vehicle_type", length = 45, nullable = false)
	private String slotVehicleType;

	@Column(name = "slot_isactive", nullable = false)
	private Boolean slotIsActive;

	@Column(name = "slot_created_at", nullable = false, updatable = false)
	private LocalDateTime slotCreatedAt;

	// Constructors
	public Slot() {
	}

	public Slot(Floor floor, String slotNumber, String slotVehicleType, Boolean slotIsActive,
			LocalDateTime slotCreatedAt) {
		this.floor = floor;
		this.slotNumber = slotNumber;
		this.slotVehicleType = slotVehicleType;
		this.slotIsActive = slotIsActive;
		this.slotCreatedAt = slotCreatedAt;
	}

	@Column(name = "slot_rateper_hour", nullable = false)
	private BigDecimal ratePerHour;

	public BigDecimal getRatePerHour() {
		return ratePerHour;
	}

	public void setRatePerHour(BigDecimal ratePerHour) {
		this.ratePerHour = ratePerHour;
	}

	public Long getSlotId() {
		return slotId;
	}

	public void setSlotId(Long slotId) {
		this.slotId = slotId;
	}

	public Floor getFloor() {
		return floor;
	}

	public void setFloor(Floor floor) {
		this.floor = floor;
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

}
