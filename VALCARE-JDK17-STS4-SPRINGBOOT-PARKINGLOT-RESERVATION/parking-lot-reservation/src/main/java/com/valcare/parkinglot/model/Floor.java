package com.valcare.parkinglot.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "floors")
public class Floor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "floor_id", nullable = false)
	private Long floorId;

	@Column(name = "floor_number", nullable = false)
	private int floorNumber;

	@Column(name = "floor_total_slots", nullable = false)
	private int totalSlots;

	@Column(name = "floor_available_slots", nullable = false)
	private int availableSlots;

	// --- Constructors ---
	public Floor() {
	}

	public Floor(Long floorId, int floorNumber, int totalSlots, int availableSlots) {
		this.floorId = floorId;
		this.floorNumber = floorNumber;
		this.totalSlots = totalSlots;
		this.availableSlots = availableSlots;
	}

	public Long getFloorId() {
		return floorId;
	}

	public void setFloorId(Long floorId) {
		this.floorId = floorId;
	}

	public int getFloorNumber() {
		return floorNumber;
	}

	public void setFloorNumber(int floorNumber) {
		this.floorNumber = floorNumber;
	}

	public int getTotalSlots() {
		return totalSlots;
	}

	public void setTotalSlots(int totalSlots) {
		this.totalSlots = totalSlots;
	}

	public int getAvailableSlots() {
		return availableSlots;
	}

	public void setAvailableSlots(int availableSlots) {
		this.availableSlots = availableSlots;
	}

}
