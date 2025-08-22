package com.valcare.parkinglot.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class ReservationRequest {

	@NotNull(message = "Slot ID is required")
	private Long slotId;

	@NotNull(message = "Vehicle Type ID is required")
	private Long vehicleTypeId;

	@NotBlank(message = "Vehicle number is required")
	@Pattern(regexp = "^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$", message = "Vehicle number must match the format XX00XX0000")
	private String reservVehicleNumber;

	@NotBlank(message = "Vehicle type is required")
	private String reservVehicleType;

	@NotNull(message = "Reservation start time is required")
	@Future(message = "Start time must be in the future")
	private LocalDateTime reservStartTime;

	@NotNull(message = "Reservation end time is required")
	@Future(message = "End time must be in the future")
	private LocalDateTime reservEndTime;

	public Long getSlotId() {
		return slotId;
	}

	public void setSlotId(Long slotId) {
		this.slotId = slotId;
	}

	public Long getVehicleTypeId() {
		return vehicleTypeId;
	}

	public void setVehicleTypeId(Long vehicleTypeId) {
		this.vehicleTypeId = vehicleTypeId;
	}

	public String getReservVehicleNumber() {
		return reservVehicleNumber;
	}

	public void setReservVehicleNumber(String reservVehicleNumber) {
		this.reservVehicleNumber = reservVehicleNumber;
	}

	public String getReservVehicleType() {
		return reservVehicleType;
	}

	public void setReservVehicleType(String reservVehicleType) {
		this.reservVehicleType = reservVehicleType;
	}

	public LocalDateTime getReservStartTime() {
		return reservStartTime;
	}

	public void setReservStartTime(LocalDateTime reservStartTime) {
		this.reservStartTime = reservStartTime;
	}

	public LocalDateTime getReservEndTime() {
		return reservEndTime;
	}

	public void setReservEndTime(LocalDateTime reservEndTime) {
		this.reservEndTime = reservEndTime;
	}

	@Override
	public String toString() {
		return "ReservationRequest [slotId=" + slotId + ", vehicleTypeId=" + vehicleTypeId + ", reservVehicleNumber="
				+ reservVehicleNumber + ", reservVehicleType=" + reservVehicleType + ", reservStartTime="
				+ reservStartTime + ", reservEndTime=" + reservEndTime + "]";
	}

}
