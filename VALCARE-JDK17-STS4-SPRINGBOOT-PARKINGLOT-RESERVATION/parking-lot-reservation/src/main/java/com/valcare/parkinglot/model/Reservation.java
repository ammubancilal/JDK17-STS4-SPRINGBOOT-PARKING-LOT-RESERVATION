package com.valcare.parkinglot.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "reservations")
public class Reservation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "reserv_id")
	private Long reservId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "slot_id", nullable = false)
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	private Slot slot; // Foreign key to slots table

	@Column(name = "reserv_vehicle_number", length = 20, nullable = false)
	private String reservVehicleNumber;

	@Column(name = "reserv_vehicle_type", length = 20, nullable = false)
	private String reservVehicleType;

	@Column(name = "reserv_start_time", nullable = false)
	private LocalDateTime reservStartTime;

	@Column(name = "reserv_end_time", nullable = false)
	private LocalDateTime reservEndTime;

	@Column(name = "reserv_total_hours", nullable = false)
	private Integer reservTotalHours;

	@Column(name = "reserv_total_cost", precision = 10, scale = 2, nullable = false)
	private BigDecimal reservTotalCost;

	@Enumerated(EnumType.STRING)
	@Column(name = "reserv_status", nullable = false)
	private ReservationStatus reservStatus;

	@Column(name = "reserv_created_at", nullable = false, updatable = false)
	private LocalDateTime reservCreatedAt;

	// optimistic locking field
	// JPA automatically increments version each time a row is updated.
	// If two transactions try to update the same row, the second one will fail with
	// an OptimisticLockException.
	@Version
	private Long version;
	
	
	/*
	 * @ManyToOne
	 * 
	 * @JoinColumn(name = "slot_id") private ParkingSlot parkingSlot;
	 */

	// Constructors
	public Reservation() {
	}

	public Reservation(Slot slot, String reservVehicleNumber, String reservVehicleType, LocalDateTime reservStartTime,
			LocalDateTime reservEndTime, Integer reservTotalHours, BigDecimal reservTotalCost,
			ReservationStatus reservStatus, LocalDateTime reservCreatedAt) {
		this.slot = slot;
		this.reservVehicleNumber = reservVehicleNumber;
		this.reservVehicleType = reservVehicleType;
		this.reservStartTime = reservStartTime;
		this.reservEndTime = reservEndTime;
		this.reservTotalHours = reservTotalHours;
		this.reservTotalCost = reservTotalCost;
		this.reservStatus = reservStatus;
		this.reservCreatedAt = reservCreatedAt;
	}

	public Long getReservId() {
		return reservId;
	}

	public void setReservId(Long reservId) {
		this.reservId = reservId;
	}

	public Slot getSlot() {
		return slot;
	}

	public void setSlot(Slot slot) {
		this.slot = slot;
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

	public Integer getReservTotalHours() {
		return reservTotalHours;
	}

	public void setReservTotalHours(Integer reservTotalHours) {
		this.reservTotalHours = reservTotalHours;
	}

	public BigDecimal getReservTotalCost() {
		return reservTotalCost;
	}

	public void setReservTotalCost(BigDecimal reservTotalCost) {
		this.reservTotalCost = reservTotalCost;
	}

	public ReservationStatus getReservStatus() {
		return reservStatus;
	}

	public void setReservStatus(ReservationStatus reservStatus) {
		this.reservStatus = reservStatus;
	}

	public LocalDateTime getReservCreatedAt() {
		return reservCreatedAt;
	}

	public void setReservCreatedAt(LocalDateTime reservCreatedAt) {
		this.reservCreatedAt = reservCreatedAt;
	}

}
