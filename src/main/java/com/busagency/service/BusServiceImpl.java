package com.busagency.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busagency.entity.Bus;
import com.busagency.repository.BusRepository;

/*
 * Service implementation contains business logic 
 * and communicates with the repository layer
 */

@Service
public class BusServiceImpl implements BusService{
   
	
	@Autowired
	private BusRepository busRepository;
	
	public Bus saveBus(Bus bus) {
		return busRepository.save(bus);
	}
	
	@Override
	public List<Bus> getAllBuses(){
		return busRepository.findAll();
	}
	
	
	@Override
	public Bus getBusById(Long id) {
	    Optional<Bus> optionalBus = busRepository.findById(id);

	    if (optionalBus.isPresent()) {
	        return optionalBus.get();
	    } else {
	        throw new IllegalArgumentException("Invalid bus ID: " + id);
	    }
	}
	
	@Override
	public Bus updateBus(Long id, Bus bus) {

	    // Step 1: Fetch existing bus from DB
	    Bus existingBus = busRepository.findById(id)
	            .orElseThrow(() -> new IllegalArgumentException("Invalid bus ID: " + id));

	    // Step 2: Update fields
	    existingBus.setName(bus.getName());
	    existingBus.setSource(bus.getSource());
	    existingBus.setDestination(bus.getDestination());
	    existingBus.setSeats(bus.getSeats());
	    existingBus.setFare(bus.getFare());

	    // Step 3: Save updated entity
	    return busRepository.save(existingBus);
	}

	
	@Override
	public void deleteBus(Long id) {
		Bus bus= getBusById(id);
		busRepository.delete(bus);
	}

}
