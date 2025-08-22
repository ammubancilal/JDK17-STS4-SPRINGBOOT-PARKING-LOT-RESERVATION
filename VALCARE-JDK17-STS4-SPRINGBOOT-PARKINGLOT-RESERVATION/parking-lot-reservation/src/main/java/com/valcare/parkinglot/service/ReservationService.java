package com.valcare.parkinglot.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.valcare.parkinglot.dto.ReservationRequest;
import com.valcare.parkinglot.model.Reservation;

public interface ReservationService {

	Reservation reserveSlot(ReservationRequest request);

	Optional<Reservation> getReservationById(Long id);

	boolean cancelReservation(Long id);
	Page<Reservation> getAllReservations(Pageable pageable);


}
