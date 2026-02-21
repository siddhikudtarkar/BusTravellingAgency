package com.busagency.service;

import java.util.List;

import com.busagency.entity.Bus;

/*
 * Service interface defines business operations
 * independent of controller or ui
 */
public interface BusService {

	
	Bus saveBus(Bus bus);
	
	List<Bus> getAllBuses();
	
	Bus getBusById(Long id);
	
	Bus updateBus(Long id,Bus bus);
	
	void deleteBus(Long id);
}
