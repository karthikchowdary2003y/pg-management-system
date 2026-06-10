package com.karthik.pgmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RentInvoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private LocalDate invoiceDate;
    private LocalDate dueDate;

    private String status; // PAID / UNPAID

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}