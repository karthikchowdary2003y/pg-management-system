package com.karthik.pgmanagement.controller;

import com.karthik.pgmanagement.entity.Complaint;
import com.karthik.pgmanagement.service.ComplaintService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@RequiredArgsConstructor
public class ComplaintController {

    private final ComplaintService complaintService;

    @PostMapping("/{userId}")
    public Complaint raiseComplaint(
            @PathVariable Long userId,
            @RequestBody Complaint complaint) {

        return complaintService.raiseComplaint(userId, complaint);
    }

    @GetMapping
    public List<Complaint> getAllComplaints() {
        return complaintService.getAllComplaints();
    }
}