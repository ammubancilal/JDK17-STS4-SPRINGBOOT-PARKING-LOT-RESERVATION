package com.valcare.parkinglot.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.valcare.parkinglot.dto.SlotRequest;
import com.valcare.parkinglot.model.Floor;
import com.valcare.parkinglot.model.Slot;
import com.valcare.parkinglot.repository.FloorRepository;
import com.valcare.parkinglot.repository.SlotRepository;

@Service
public class SlotServiceImpl implements SlotService {

	private final SlotRepository slotRepository;
	private final FloorRepository floorRepository;

	@Autowired
	public SlotServiceImpl(SlotRepository slotRepository, FloorRepository floorRepository) {
		this.slotRepository = slotRepository;
		this.floorRepository = floorRepository; // properly injected
	}

	@Override
	public Slot createSlot(SlotRequest request) {
		Floor floor = floorRepository.findById(request.getFloorId())
				.orElseThrow(() -> new RuntimeException("Floor not found"));

		Slot slot = new Slot();
		slot.setFloor(floor);
		slot.setSlotNumber(request.getSlotNumber());
		slot.setSlotVehicleType(request.getSlotVehicleType());
		slot.setSlotIsActive(request.getSlotIsActive());
		slot.setRatePerHour(request.getRatePerHour());
		slot.setSlotCreatedAt(LocalDateTime.now());

		return slotRepository.save(slot);
	}

	// update the existing slot by id
	@Override
	public Slot updateSlot(Long slotId, SlotRequest slotRequest) {
		Slot slot = slotRepository.findById(slotId)
				.orElseThrow(() -> new RuntimeException("Slot not found with id " + slotId));

		Floor floor = floorRepository.findById(slotRequest.getFloorId())
				.orElseThrow(() -> new RuntimeException("Floor not found"));

		slot.setSlotNumber(slotRequest.getSlotNumber());
		slot.setSlotVehicleType(slotRequest.getSlotVehicleType());
		slot.setSlotIsActive(slotRequest.getSlotIsActive());
		slot.setFloor(floor);

		return slotRepository.save(slot);
	}

	// Delete the slot by Id
	@Override
	public void deleteSlot(Long slotId) {
		Slot slot = slotRepository.findById(slotId)
				.orElseThrow(() -> new RuntimeException("Slot not found with id " + slotId));
		slotRepository.delete(slot);

	}

	// Get the Slot details by id
	@Override
	public Optional<Slot> getSlotById(Long slotId) {
		return slotRepository.findById(slotId);
	}

	// Get the list of slots
	@Override
	public List<Slot> getAllSlots() {
		return slotRepository.findAll();
	}

	// List the available slots not overlapping with existing reservations

	/*
	 * public List<Slot> getAvailableSlots(LocalDateTime requestedStart,
	 * LocalDateTime requestedEnd) { return
	 * slotRepository.findAvailableSlots(requestedStart, requestedEnd); }
	 */
	@Override
	public Page<Slot> getAvailableSlots(LocalDateTime start, LocalDateTime end, Pageable pageable) {
		return slotRepository.findAvailableSlots(start, end, pageable);
	}

}
