package com.busagency.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.busagency.entity.Bus;

/**
 * BusRepository provides CRUD operations for Bus Entity
 * 	Extends JpaRepository which has built-in methods like:
 * - save(): to insert/update a bus 
 * - findAll(): to get all buses
 * -findById(): to get bus by ID
 * -deleteById():to delete bus
 */

@Repository
public interface BusRepository extends JpaRepository<Bus,Long>{
}
