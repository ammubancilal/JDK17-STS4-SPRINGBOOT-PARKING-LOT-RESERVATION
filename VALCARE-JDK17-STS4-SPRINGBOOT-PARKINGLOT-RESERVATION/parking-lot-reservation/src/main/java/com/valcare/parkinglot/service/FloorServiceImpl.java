package com.valcare.parkinglot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.valcare.parkinglot.model.Floor;
import com.valcare.parkinglot.repository.FloorRepository;

@Service
public class FloorServiceImpl implements FloorService {

	private final FloorRepository floorRepository;

	public FloorServiceImpl(FloorRepository floorRepository) {
		this.floorRepository = floorRepository;
	}

	@Override
	public List<Floor> getAllFloors() {
		return floorRepository.findAll();
	}

	@Override
	public Optional<Floor> getFloorById(Long id) {
		return floorRepository.findById(id);
	}

	@Override
	public Floor updateFloor(Long id, Floor updatedFloor) {
		return floorRepository.findById(id).map(existingFloor -> {
			existingFloor.setFloorNumber(updatedFloor.getFloorNumber());
			existingFloor.setTotalSlots(updatedFloor.getTotalSlots());
			existingFloor.setAvailableSlots(updatedFloor.getAvailableSlots());
			return floorRepository.save(existingFloor);
		}).orElseThrow(() -> new RuntimeException("Floor not found with id " + id));
	}

	@Override
	public void deleteFloor(Long id) {
		floorRepository.deleteById(id);
	}

	@Override
	public Floor createFloor(Floor floor) {
		return floorRepository.save(floor);
	}
}
