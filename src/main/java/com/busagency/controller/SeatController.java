package com.busagency.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.busagency.entity.Bus;
import com.busagency.service.BookingService;
import com.busagency.service.BusService;

@Controller
@RequestMapping("/bus")
public class SeatController {

    @Autowired
    private BookingService bookingService; // To check booked seats

    @Autowired
    private BusService busService;

    @GetMapping("/seat-layout/{busId}")
    public String seatLayout(@PathVariable Long busId, Model model) {

        Bus bus = busService.getBusById(busId);
        model.addAttribute("bus", bus);

        
        List<Integer> bookedSeats = bookingService.getBookedSeatsByBus(bus);
        model.addAttribute("bookedSeats", bookedSeats);

        return "seat-layout";
    }

}
