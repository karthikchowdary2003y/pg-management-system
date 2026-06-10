package com.karthik.pgmanagement.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class VisitorResponse {

    private Long id;
    private String visitorName;
    private String phone;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private Long userId;

}