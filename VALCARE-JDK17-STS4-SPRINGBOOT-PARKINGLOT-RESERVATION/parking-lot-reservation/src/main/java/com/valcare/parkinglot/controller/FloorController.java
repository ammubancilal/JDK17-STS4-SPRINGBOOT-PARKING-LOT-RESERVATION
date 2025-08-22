package com.valcare.parkinglot.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.valcare.parkinglot.model.Floor;
import com.valcare.parkinglot.service.FloorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/floors")
@Tag(name = "Floor Management", description = "APIs for managing parking floors")
public class FloorController {

	private final FloorService floorService;

	public FloorController(FloorService floorService) {
		this.floorService = floorService;
	}

	// Get the list of all floors
	@GetMapping
	@Operation(summary = "Get all floors", description = "Retrieve a list of all parking floors")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Successfully retrieved list") })
	public List<Floor> getAllFloors() {
		return floorService.getAllFloors();
	}

	// create a parking floor
	@PostMapping
	@Operation(summary = "Create a new floor", description = "Add a new parking floor")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Floor created successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid input") })
	public Floor createFloor(@RequestBody Floor floor) {
		return floorService.createFloor(floor);
	}

	// Update Floor with id
	@Operation(summary = "Update an existing floor", description = "Update details of a floor by ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Floor updated successfully"),
			@ApiResponse(responseCode = "404", description = "Floor not found") })
	@PutMapping("/{id}")
	public Floor updateFloor(@PathVariable Long id, @RequestBody Floor updatedFloor) {
		return floorService.updateFloor(id, updatedFloor);
	}

	// Delete the floor with the specified id
	@Operation(summary = "Delete a floor", description = "Delete a floor by ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Floor deleted successfully"),
			@ApiResponse(responseCode = "404", description = "Floor not found") })
	@DeleteMapping("/{id}")
	public String deleteFloor(@PathVariable Long id) {
		floorService.deleteFloor(id);
		return "Floor with id " + id + " deleted successfully.";
	}

}
