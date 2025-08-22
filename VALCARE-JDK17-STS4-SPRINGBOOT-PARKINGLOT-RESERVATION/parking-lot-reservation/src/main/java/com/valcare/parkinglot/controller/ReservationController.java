package com.valcare.parkinglot.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.valcare.parkinglot.dto.ReservationRequest;
import com.valcare.parkinglot.model.Floor;
import com.valcare.parkinglot.model.Reservation;
import com.valcare.parkinglot.service.ReservationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/reservations")

@Tag(name = "Reservation Management", description = "APIs for managing parking lot reservations")
public class ReservationController {

	private final ReservationService reservationService;

	public ReservationController(ReservationService reservationService) {
		this.reservationService = reservationService;
	}

	// Get all reservations
	@GetMapping
	@Operation(summary = "Get all reservations (paginated)", description = "Fetches a paginated list of all reservations in the system.", responses = {
			@ApiResponse(responseCode = "200", description = "Paginated list of reservations", content = @Content(schema = @Schema(implementation = Reservation.class))) })
	public ResponseEntity<Page<Reservation>> getAllReservations(
			@PageableDefault(size = 10, page = 0, sort = "reservCreatedAt") Pageable pageable) {
		Page<Reservation> reservations = reservationService.getAllReservations(pageable);
		return ResponseEntity.ok(reservations);
	}

	@PostMapping("/reserve")
	@Operation(summary = "Reserve a parking slot", description = "Creates a new reservation for a given slot and vehicle.", responses = {
			@ApiResponse(responseCode = "200", description = "Reservation created successfully", content = @Content(schema = @Schema(implementation = Reservation.class))),
			@ApiResponse(responseCode = "400", description = "Invalid request", content = @Content),
			@ApiResponse(responseCode = "404", description = "Slot not found", content = @Content),
			@ApiResponse(responseCode = "409", description = "Slot already booked", content = @Content) })

	public ResponseEntity<Reservation> reserveSlot(@Valid @RequestBody ReservationRequest request) {
		Reservation reservation = reservationService.reserveSlot(request);
		return ResponseEntity.ok(reservation);
	}

	// Get the reservation details by id
	@GetMapping("/{id}")

	@Operation(summary = "Get reservation details", description = "Fetch reservation details by reservation ID.", responses = {
			@ApiResponse(responseCode = "200", description = "Reservation found", content = @Content(schema = @Schema(implementation = Reservation.class))),
			@ApiResponse(responseCode = "404", description = "Reservation not found", content = @Content) })

	public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
		return reservationService.getReservationById(id).map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	// Delete the existing reservation by id
	@DeleteMapping("/{id}")

	@Operation(summary = "Cancel a reservation", description = "Cancels an existing reservation by ID.", responses = {
			@ApiResponse(responseCode = "200", description = "Reservation canceled successfully", content = @Content(schema = @Schema(example = "{\"message\": \"Reservation with ID 1 has been canceled successfully.\"}"))),
			@ApiResponse(responseCode = "404", description = "Reservation not found", content = @Content(schema = @Schema(example = "{\"error\": \"Reservation with ID 1 not found.\"}"))) })
	public ResponseEntity<Map<String, String>> cancelReservation(@PathVariable Long id) {
		boolean canceled = reservationService.cancelReservation(id);
		Map<String, String> response = new HashMap<>();

		if (canceled) {
			response.put("message", "Reservation with ID " + id + " has been canceled successfully.");
			return ResponseEntity.ok(response);
		} else {
			response.put("error", "Reservation with ID " + id + " not found.");
			return ResponseEntity.status(404).body(response);
		}
	}

}
