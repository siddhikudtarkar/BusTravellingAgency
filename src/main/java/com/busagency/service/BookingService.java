package com.busagency.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busagency.entity.Booking;
import com.busagency.entity.Bus;
import com.busagency.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Booking ID"));
    }

    public Booking saveBooking(Booking booking) {

        Booking existing = bookingRepository
                .findByBusAndSeatNoAndStatus(
                        booking.getBus(),
                        booking.getSeatNo(),
                        "CONFIRMED");

        if (existing != null) {
            throw new IllegalStateException("Seat already booked");
        }

        return bookingRepository.save(booking);
    }

    public List<Integer> getBookedSeatsByBus(Bus bus) {
        return bookingRepository.findByBusAndStatus(bus, "CONFIRMED")
                .stream()
                .map(Booking::getSeatNo)
                .toList();
    }
    
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Booking ID"));
        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
    }
}
