package com.karthik.pgmanagement.controller;

import com.karthik.pgmanagement.entity.Payment;
import com.karthik.pgmanagement.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/{bookingId}")
    public Payment makePayment(
            @PathVariable Long bookingId,
            @RequestBody Payment payment) {

        return paymentService.makePayment(bookingId, payment);
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }
}