package com.karthik.pgmanagement.dto;

import lombok.Data;

@Data
public class RoomResponse {

    private Long id;
    private String roomNumber;
    private String type;
    private Double rent;
    private Integer capacity;

}