package com.valcare.parkinglot.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.valcare.parkinglot.model.Reservation;
import com.valcare.parkinglot.model.Slot;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

	boolean existsBySlotAndReservStartTimeLessThanEqualAndReservEndTimeGreaterThanEqual(Slot slot,
			LocalDateTime endTime, LocalDateTime startTime);
}
