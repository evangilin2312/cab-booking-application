package com.example.cabbooking.controller;

import com.example.cabbooking.model.Booking;
import com.example.cabbooking.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {
    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("bookings", service.getAllBookings());
        return "index";
    }

    @PostMapping("/book")
    @ResponseBody
    public String bookCab(@RequestParam String pickup, @RequestParam String drop) {
        Booking booking = service.createBooking(pickup, drop);
        return "✅ Cab booked successfully from " + booking.getPickupLocation() + " to " + booking.getDropLocation() + "!";
    }

    @GetMapping("/bookings")
    @ResponseBody
    public java.util.List<Booking> getAll() {
        return service.getAllBookings();
    }
}
