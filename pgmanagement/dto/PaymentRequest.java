package com.karthik.pgmanagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

    private Long bookingId;
    private double amount;
    private String paymentMethod;

}