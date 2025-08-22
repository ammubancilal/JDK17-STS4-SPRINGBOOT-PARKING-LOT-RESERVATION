package com.valcare.parkinglot.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.valcare.parkinglot.model.Slot;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {

	@Query("SELECT s FROM Slot s WHERE s.slotIsActive = true AND s.slotId NOT IN ("
			+ "SELECT r.slot.slotId FROM Reservation r "
			+ "WHERE r.reservStartTime < :end AND r.reservEndTime > :start)")
	Page<Slot> findAvailableSlots(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end,
			Pageable pageable);
}
