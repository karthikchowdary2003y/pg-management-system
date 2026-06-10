package com.karthik.pgmanagement.service;

import com.karthik.pgmanagement.entity.Booking;
import com.karthik.pgmanagement.entity.Payment;
import com.karthik.pgmanagement.repository.BookingRepository;
import com.karthik.pgmanagement.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    public Payment makePayment(Long bookingId, Payment payment) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        payment.setBooking(booking);
        payment.setPaymentDate(LocalDate.now());
        payment.setStatus("PAID");

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}