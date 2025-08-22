package com.valcare.parkinglot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.valcare.parkinglot.model.Slot;
import com.valcare.parkinglot.model.VehicleType;

public interface VehicleTypeRepository extends JpaRepository<VehicleType, Long> {

	// Find by name (e.g., "Car", "Bike")

	Optional<VehicleType> findByVehicleTypeName(String vehicleTypeName);
}
