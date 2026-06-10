package com.karthik.pgmanagement.service;

import com.karthik.pgmanagement.entity.RentInvoice;
import com.karthik.pgmanagement.entity.User;
import com.karthik.pgmanagement.repository.RentInvoiceRepository;
import com.karthik.pgmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentSchedulerService {

    private final UserRepository userRepository;
    private final RentInvoiceRepository invoiceRepository;

    public void generateMonthlyRent() {

        List<User> users = userRepository.findAll();

        for (User user : users) {

            RentInvoice invoice = new RentInvoice();
            invoice.setUser(user);
            invoice.setAmount(5000.0); // default rent
            invoice.setInvoiceDate(LocalDate.now());
            invoice.setDueDate(LocalDate.now().plusDays(7));
            invoice.setStatus("UNPAID");

            invoiceRepository.save(invoice);
        }
    }
}