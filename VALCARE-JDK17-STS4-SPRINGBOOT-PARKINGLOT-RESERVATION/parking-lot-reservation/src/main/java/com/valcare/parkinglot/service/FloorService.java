package com.valcare.parkinglot.service;

import java.util.List;
import java.util.Optional;

import com.valcare.parkinglot.model.Floor;

public interface FloorService {

	List<Floor> getAllFloors();

	Optional<Floor> getFloorById(Long id);

	Floor updateFloor(Long id, Floor updatedFloor);

	void deleteFloor(Long id);

	Floor createFloor(Floor floor);

}
