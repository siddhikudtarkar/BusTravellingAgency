package com.busagency.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.busagency.entity.Booking;
import com.busagency.entity.Bus;
import com.busagency.service.BookingService;
import com.busagency.service.BusServiceImpl;


@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BusServiceImpl busService;   // ✅ inject bean

    @GetMapping("/select/{busId}/{seatNo}")
    public String selectSeat(
            @PathVariable Long busId,
            @PathVariable int seatNo,
            Model model) {

       
        Bus bus = busService.getBusById(busId);

        Booking booking = new Booking();
        booking.setBus(bus);
        booking.setSeatNo(seatNo);

        model.addAttribute("booking", booking);
        return "passenger-form";
    }

    @PostMapping("/save")
    public String saveBooking(@ModelAttribute Booking booking) {

        booking.setStatus("PENDING");
        bookingService.saveBooking(booking);

        return "redirect:/paypal/pay/" + booking.getId();
    }

    @PostMapping("/cancel/{bookingId}")
    public String cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
        return "redirect:/bus/list";
    }

}
