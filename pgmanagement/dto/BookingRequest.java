package com.karthik.pgmanagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequest {

    private Long userId;
    private Long bedId;
    private String checkInDate;

}