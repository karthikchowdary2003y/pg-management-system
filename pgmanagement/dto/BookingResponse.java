package com.karthik.pgmanagement.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingResponse {

    private Long id;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status;

    private Long userId;
    private Long bedId;

}