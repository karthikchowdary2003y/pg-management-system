package com.karthik.pgmanagement.repository;

import com.karthik.pgmanagement.entity.Bed;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BedRepository extends JpaRepository<Bed, Long> {

    List<Bed> findByRoomId(Long roomId);

    List<Bed> findByOccupiedFalse(); // available beds
}