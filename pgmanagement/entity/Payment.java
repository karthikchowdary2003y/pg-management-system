package com.karthik.pgmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private String paymentMethod; // UPI / CASH / CARD
    private String status; // PAID / PENDING

    private LocalDate paymentDate;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
}