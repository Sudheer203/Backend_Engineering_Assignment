package com.sudheer.booking_system.repository;

import com.sudheer.booking_system.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {

    // CORRECT for ManyToOne field: offering
    List<Session> findByOffering_Id(Long offeringId);

    // for teacher filtering
    List<Session> findByTeacherId(Long teacherId);

}