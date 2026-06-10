package com.karthik.pgmanagement.service;

import com.karthik.pgmanagement.entity.*;
import com.karthik.pgmanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final BedRepository bedRepository;

    public Booking createBooking(Long userId, Long bedId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Bed bed = bedRepository.findById(bedId)
                .orElseThrow(() -> new RuntimeException("Bed not found"));

        if (bed.isOccupied()) {
            throw new RuntimeException("Bed already occupied");
        }

        bed.setOccupied(true);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setBed(bed);
        booking.setCheckInDate(LocalDate.now());
        booking.setStatus("ACTIVE");

        bedRepository.save(bed);

        return bookingRepository.save(booking);
    }
}