package com.sudheer.booking_system.service;

import com.sudheer.booking_system.dto.OfferingDTO;
import com.sudheer.booking_system.entity.Course;
import com.sudheer.booking_system.entity.Offering;
import com.sudheer.booking_system.exception.ResourceNotFoundException;
import com.sudheer.booking_system.repository.CourseRepository;
import com.sudheer.booking_system.repository.OfferingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OfferingService {

    private final OfferingRepository offeringRepository;
    private final CourseRepository courseRepository;

    public OfferingService(OfferingRepository offeringRepository,
                           CourseRepository courseRepository) {
        this.offeringRepository = offeringRepository;
        this.courseRepository = courseRepository;
    }

    // CREATE OFFERING
    public OfferingDTO createOffering(OfferingDTO dto) {

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Offering offering = new Offering();
        offering.setBatchName(dto.getBatchName());
        offering.setTeacherId(dto.getTeacherId());
        offering.setCourse(course);

        Offering saved = offeringRepository.save(offering);

        return mapToDTO(saved);
    }

    // GET ALL
    public List<OfferingDTO> getAllOfferings() {
        return offeringRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // GET BY ID
    public OfferingDTO getOfferingById(Long id) {

        Offering offering = offeringRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Offering not found"));

        return mapToDTO(offering);
    }

    // UPDATE
    public OfferingDTO updateOffering(Long id, OfferingDTO dto) {

        Offering existing = offeringRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Offering not found"));

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        existing.setBatchName(dto.getBatchName());
        existing.setTeacherId(dto.getTeacherId());
        existing.setCourse(course);

        Offering updated = offeringRepository.save(existing);

        return mapToDTO(updated);
    }

    // DELETE
    public void deleteOffering(Long id) {

        Offering existing = offeringRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Offering not found"));

        offeringRepository.delete(existing);
    }

    // MAPPER (CLEAN & SAFE)
    private OfferingDTO mapToDTO(Offering o) {

        OfferingDTO dto = new OfferingDTO();
        dto.setId(o.getId());
        dto.setBatchName(o.getBatchName());
        dto.setCourseId(o.getCourse().getId());

        return dto;
    }
}