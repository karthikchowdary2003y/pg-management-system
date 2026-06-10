package com.karthik.pgmanagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomRequest {

    private String roomNumber;
    private String type;
    private double rent;
    private int capacity;

}