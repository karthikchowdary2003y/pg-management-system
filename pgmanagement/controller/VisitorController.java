package com.karthik.pgmanagement.controller;

import com.karthik.pgmanagement.dto.VisitorRequest;
import com.karthik.pgmanagement.dto.VisitorResponse;
import com.karthik.pgmanagement.service.VisitorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visitors")
@RequiredArgsConstructor
public class VisitorController {

    private final VisitorService visitorService;

    @PostMapping
    public VisitorResponse createVisitor(@RequestBody VisitorRequest request) {
        return visitorService.createVisitor(request);
    }
}