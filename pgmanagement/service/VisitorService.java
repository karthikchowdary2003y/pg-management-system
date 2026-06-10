package com.karthik.pgmanagement.service;

import com.karthik.pgmanagement.dto.VisitorRequest;
import com.karthik.pgmanagement.dto.VisitorResponse;
import com.karthik.pgmanagement.entity.User;
import com.karthik.pgmanagement.entity.Visitor;
import com.karthik.pgmanagement.repository.UserRepository;
import com.karthik.pgmanagement.repository.VisitorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VisitorService {

    private final VisitorRepository visitorRepository;
    private final UserRepository userRepository;

    public VisitorResponse createVisitor(VisitorRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Visitor visitor = new Visitor();
        visitor.setVisitorName(request.getVisitorName());
        visitor.setPhone(request.getPhone());
        visitor.setCheckInTime(request.getCheckInTime());
        visitor.setCheckOutTime(request.getCheckOutTime());
        visitor.setUser(user);

        Visitor savedVisitor = visitorRepository.save(visitor);

        VisitorResponse response = new VisitorResponse();
        response.setId(savedVisitor.getId());
        response.setVisitorName(savedVisitor.getVisitorName());
        response.setPhone(savedVisitor.getPhone());
        response.setCheckInTime(savedVisitor.getCheckInTime());
        response.setCheckOutTime(savedVisitor.getCheckOutTime());
        response.setUserId(user.getId());

        return response;
    }
}