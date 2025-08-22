package com.valcare.parkinglot.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.valcare.parkinglot.dto.SlotRequest;
import com.valcare.parkinglot.dto.SlotResponse;
import com.valcare.parkinglot.model.Slot;
import com.valcare.parkinglot.service.SlotService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/slots")
public class SlotController {

	private final SlotService slotService;

	@Autowired
	public SlotController(SlotService slotService) {
		this.slotService = slotService;
	}

	// Helper method to map entity -> SlotResponse Entity
	private SlotResponse mapToResponse(Slot slot) {
		return new SlotResponse(slot.getSlotId(), slot.getFloor() != null ? slot.getFloor().getFloorId() : null,
				slot.getSlotNumber(), slot.getSlotVehicleType(), slot.getSlotIsActive(), slot.getSlotCreatedAt(),
				slot.getRatePerHour());
	}

	@PostMapping
	@Operation(summary = "Create a new slot", description = "Adds a new parking slot to the system.", responses = {
			@ApiResponse(responseCode = "200", description = "Slot created successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Slot.class))) })
	public ResponseEntity<SlotResponse> createSlot(@Valid @RequestBody SlotRequest slot) {
		Slot createdSlot = slotService.createSlot(slot);
		return ResponseEntity.ok(mapToResponse(createdSlot));
	}

	@PutMapping("/{id}")

	@Operation(summary = "Update a slot", description = "Updates details of an existing parking slot.", responses = {
			@ApiResponse(responseCode = "200", description = "Slot updated successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Slot.class))),
			@ApiResponse(responseCode = "404", description = "Slot not found") })
	public ResponseEntity<SlotResponse> updateSlot(@PathVariable Long id, @Valid @RequestBody SlotRequest slotDetails) {

		Slot updatedSlot = slotService.updateSlot(id, slotDetails);

		return ResponseEntity.ok(mapToResponse(updatedSlot));
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete a slot", description = "Deletes a parking slot by its ID.", responses = {
			@ApiResponse(responseCode = "200", description = "Slot deleted successfully"),
			@ApiResponse(responseCode = "404", description = "Slot not found") })

	public ResponseEntity<String> deleteSlot(@PathVariable Long id) {
		slotService.deleteSlot(id);
		return ResponseEntity.ok("Slot deleted successfully!");
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get slot by ID", description = "Retrieves details of a slot by its ID.", responses = {
			@ApiResponse(responseCode = "200", description = "Slot found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Slot.class))),
			@ApiResponse(responseCode = "404", description = "Slot not found") })
	public ResponseEntity<Slot> getSlotById(@PathVariable Long id) {
		return slotService.getSlotById(id).map(ResponseEntity::ok)
				.orElseThrow(() -> new RuntimeException("Slot not found with id " + id));
	}

	@GetMapping
	@Operation(summary = "Get all slots", description = "Retrieves a list of all parking slots.", responses = {
			@ApiResponse(responseCode = "200", description = "List of slots", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Slot.class))) })
	public ResponseEntity<List<Slot>> getAllSlots() {
		return ResponseEntity.ok(slotService.getAllSlots());
	}

	// Lists all slots not overlapping with existing reservations,List available
	// slots in a given time range
	// Implemented Pagination and Sorting
	@GetMapping("/available")
	@Operation(summary = "Get available slots", description = "Lists all slots that are available (not overlapping with existing reservations) within the given time range. Supports pagination and sorting.", responses = {
			@ApiResponse(responseCode = "200", description = "List of available slots", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Slot.class))),
			@ApiResponse(responseCode = "400", description = "Invalid request parameters") })
	public ResponseEntity<Page<Slot>> getAvailableSlots(
			@RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
			@RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "slotNumber") String sortBy,
			@RequestParam(defaultValue = "asc") String sortDir) {

		Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Slot> availableSlots = slotService.getAvailableSlots(start, end, pageable);

		return ResponseEntity.ok(availableSlots);
	}

}
