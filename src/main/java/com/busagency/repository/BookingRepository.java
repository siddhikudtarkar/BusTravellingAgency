package com.busagency.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.busagency.entity.Booking;
import com.busagency.entity.Bus;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByBusAndStatus(Bus bus, String status);

    Booking findByBusAndSeatNoAndStatus(Bus bus, int seatNo, String status);
}
