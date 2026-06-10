package com.karthik.pgmanagement.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PaymentResponse {

    private Long id;
    private Double amount;
    private String paymentMethod;
    private String status;
    private LocalDate paymentDate;

}