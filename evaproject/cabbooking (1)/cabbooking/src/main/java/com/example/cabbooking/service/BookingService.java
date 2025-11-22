package com.example.cabbooking.service;

import com.example.cabbooking.model.Booking;
import com.example.cabbooking.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    private final BookingRepository repo;

    public BookingService(BookingRepository repo) {
        this.repo = repo;
    }

    public Booking createBooking(String pickup, String drop) {
        Booking booking = Booking.builder()
                .pickupLocation(pickup)
                .dropLocation(drop)
                .status("Confirmed")
                .build();
        return repo.save(booking);
    }

    public List<Booking> getAllBookings() {
        return repo.findAll();
    }
}
