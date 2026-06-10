package com.karthik.pgmanagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComplaintRequest {

    private Long userId;
    private String message;

}