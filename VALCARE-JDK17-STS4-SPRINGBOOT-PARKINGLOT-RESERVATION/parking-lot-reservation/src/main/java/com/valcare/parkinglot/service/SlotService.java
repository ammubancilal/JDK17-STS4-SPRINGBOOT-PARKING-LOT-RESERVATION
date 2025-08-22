package com.valcare.parkinglot.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.valcare.parkinglot.dto.SlotRequest;
import com.valcare.parkinglot.model.Slot;

public interface SlotService {
	Slot createSlot(SlotRequest slot);

	Slot updateSlot(Long slotId, SlotRequest slotDetails);

	void deleteSlot(Long slotId);

	Optional<Slot> getSlotById(Long slotId);

	List<Slot> getAllSlots();

	// List the available slots not overlapping with existing reservations
	Page<Slot> getAvailableSlots(LocalDateTime requestedStart, LocalDateTime requestedEnd, Pageable pageable);

}
