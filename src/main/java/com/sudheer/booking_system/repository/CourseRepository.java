package com.sudheer.booking_system.repository;

import com.sudheer.booking_system.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    // Find courses by name (optional search feature)
    List<Course> findByNameContainingIgnoreCase(String name);

    // Find courses by category (optional filter)
    List<Course> findByCategory(String category);
}