package com.valcare.parkinglot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.valcare.parkinglot.model.ParkingSlot;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {

}
