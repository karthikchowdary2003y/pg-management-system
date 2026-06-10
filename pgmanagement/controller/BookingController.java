package com.karthik.pgmanagement.controller;

import com.karthik.pgmanagement.entity.Booking;
import com.karthik.pgmanagement.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public Booking createBooking(
            @RequestParam Long userId,
            @RequestParam Long bedId) {

        return bookingService.createBooking(userId, bedId);
    }
}