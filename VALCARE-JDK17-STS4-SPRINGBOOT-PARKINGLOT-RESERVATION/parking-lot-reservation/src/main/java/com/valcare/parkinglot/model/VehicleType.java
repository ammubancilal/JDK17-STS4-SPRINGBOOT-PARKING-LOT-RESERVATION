package com.valcare.parkinglot.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicletypes")
public class VehicleType {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "vehicletyp_id")
	private Long id;

	@Column(name = "vehicletyp_name", length = 20, nullable = false, unique = true)
	private String vehicleTypeName;

	@Column(name = "vehicletyp_rateper_hour", precision = 10, scale = 2, nullable = false)
	private BigDecimal ratePerHour;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return vehicleTypeName;
	}

	public void setName(String name) {
		this.vehicleTypeName = name;
	}

	public BigDecimal getRatePerHour() {
		return ratePerHour;
	}

	public void setRatePerHour(BigDecimal ratePerHour) {
		this.ratePerHour = ratePerHour;
	}

}
