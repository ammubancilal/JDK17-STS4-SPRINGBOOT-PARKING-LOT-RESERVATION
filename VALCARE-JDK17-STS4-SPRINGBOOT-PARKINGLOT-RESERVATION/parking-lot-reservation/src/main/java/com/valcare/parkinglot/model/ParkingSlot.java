package com.valcare.parkinglot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ParkingSlot {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String slotName;

	    private int totalSlots;

	    private int availableSlots;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getSlotName() {
			return slotName;
		}

		public void setSlotName(String slotName) {
			this.slotName = slotName;
		}

		public int getTotalSlots() {
			return totalSlots;
		}

		public void setTotalSlots(int totalSlots) {
			this.totalSlots = totalSlots;
		}

		public int getAvailableSlots() {
			return availableSlots;
		}

		public void setAvailableSlots(int availableSlots) {
			this.availableSlots = availableSlots;
		}

}
