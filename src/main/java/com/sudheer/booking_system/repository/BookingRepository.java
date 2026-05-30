package com.sudheer.booking_system.repository;

import com.sudheer.booking_system.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Get all bookings of a parent
    List<Booking> findByParentId(Long parentId);

    // Used for conflict checking (can be used in concurrency upgrade later)
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT b FROM Booking b WHERE b.parentId = :parentId")
    List<Booking> findLockedByParentId(Long parentId);
}