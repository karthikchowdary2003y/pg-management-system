package com.karthik.pgmanagement.repository;

import com.karthik.pgmanagement.entity.RentInvoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RentInvoiceRepository extends JpaRepository<RentInvoice, Long> {

    List<RentInvoice> findByUserId(Long userId);

    List<RentInvoice> findByStatus(String status);
}