package com.valcare.parkinglot.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.valcare.parkinglot.repository.VehicleTypeRepository;

public class VehicleTypeServiceImpl implements VehicleTypeService {

	@Autowired
	private VehicleTypeRepository vehicleTypeRepository;

}
