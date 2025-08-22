package com.valcare.parkinglot.service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.valcare.parkinglot.dto.ReservationRequest;
import com.valcare.parkinglot.exception.SlotAlreadyBookedException;
import com.valcare.parkinglot.model.Floor;
import com.valcare.parkinglot.model.Reservation;
import com.valcare.parkinglot.model.ReservationStatus;
import com.valcare.parkinglot.model.Slot;
import com.valcare.parkinglot.repository.FloorRepository;
import com.valcare.parkinglot.repository.ReservationRepository;
import com.valcare.parkinglot.repository.SlotRepository;
import com.valcare.parkinglot.repository.VehicleTypeRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ReservationServiceImpl implements ReservationService {

	@Autowired
	private ReservationRepository reservationRepository;

	@Autowired
	private SlotRepository slotRepository;

	@Autowired
	private VehicleTypeRepository vehicleTypeRepository;
    
	@Autowired
	private FloorRepository floorRepository;

	public ReservationServiceImpl(ReservationRepository reservationRepository, SlotRepository slotRepository,FloorRepository floorRepository) {
		this.reservationRepository = reservationRepository;
		this.slotRepository = slotRepository;
		this.floorRepository = floorRepository;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Reservation reserveSlot(ReservationRequest request) {
		// 1. Check if slot exists
		Slot slot = slotRepository.findById(request.getSlotId())
				.orElseThrow(() -> new RuntimeException("Slot not found with id: " + request.getSlotId()));

		// 2. Validate start and end times
		if (request.getReservStartTime().isAfter(request.getReservEndTime())
				|| request.getReservStartTime().isEqual(request.getReservEndTime())) {
			throw new IllegalArgumentException("Start time must be before end time.");
		}

		// 3. Validate reservation duration (max 24 hours)
		long durationHours = Duration.between(request.getReservStartTime(), request.getReservEndTime()).toHours();
		if (durationHours > 24) {
			throw new IllegalArgumentException("Reservation duration cannot exceed 24 hours.");
		}

		// 3. Check availability for requested slot
		List<Slot> availableSlots = slotRepository
				.findAvailableSlots(request.getReservStartTime(), request.getReservEndTime(), Pageable.unpaged())
				.getContent();

		if (!availableSlots.contains(slot)) {
			throw new SlotAlreadyBookedException(
					"Slot " + slot.getSlotNumber() + " is already reserved for this time range.");
		}

		// 4. Calculate duration (round up partial hours)
		long hours = (long) Math
				.ceil(Duration.between(request.getReservStartTime(), request.getReservEndTime()).toMinutes() / 60.0);

		// 5. Calculate cost based on vehicle type
		BigDecimal rate;
		if (request.getReservVehicleType().equalsIgnoreCase("4 wheeler")) {
			rate = BigDecimal.valueOf(30);
		} else if (request.getReservVehicleType().equalsIgnoreCase("2 wheeler")) {
			rate = BigDecimal.valueOf(20);
		} else {
			rate = slot.getRatePerHour();
		}
		BigDecimal totalCost = rate.multiply(BigDecimal.valueOf(hours));
		
		Floor floor = slot.getFloor();

	    if (floor.getAvailableSlots() <= 0) {
	        throw new RuntimeException("No available slots on floor: " + floor.getFloorNumber());
	    }

	    // decrease available slots from the floor
	    floor.setAvailableSlots(floor.getAvailableSlots() - 1);
	    floorRepository.save(floor);
		
		

		// 6. Create reservation
		Reservation reservation = new Reservation();
		reservation.setSlot(slot);
		reservation.setReservVehicleNumber(request.getReservVehicleNumber());
		reservation.setReservVehicleType(request.getReservVehicleType());
		reservation.setReservStartTime(request.getReservStartTime());
		reservation.setReservEndTime(request.getReservEndTime());
		reservation.setReservTotalHours((int) hours);
		reservation.setReservTotalCost(totalCost);
		reservation.setReservStatus(ReservationStatus.BOOKED);
		reservation.setReservCreatedAt(LocalDateTime.now());

		// Save with optimistic lock
		return reservationRepository.save(reservation);
	}

	// Get The existing reservation details by id
	@Override
	public Optional<Reservation> getReservationById(Long id) {
		return reservationRepository.findById(id);
	}

	// Delete the existing reservation by Id
	@Override
	public boolean cancelReservation(Long id) {
		Optional<Reservation> reservationOpt = reservationRepository.findById(id);
		if (reservationOpt.isPresent()) {
			Reservation reservation = reservationOpt.get();
			// only increase slots if reservation was ACTIVE
	        if (reservation.getReservStatus() == ReservationStatus.BOOKED) {
	            Floor floor = reservation.getSlot().getFloor();
	            floor.setAvailableSlots(floor.getAvailableSlots() + 1);
	            // no need to call floorRepository.save(floor) if inside @Transactional
	        }
			reservation.setReservStatus(ReservationStatus.CANCELLED);
			reservationRepository.save(reservation);
			return true;
		}
		return false;
	}
	
	//Get the list of reservations
	@Override
	public Page<Reservation> getAllReservations(Pageable pageable) {
	    return reservationRepository.findAll(pageable);
	}

}
