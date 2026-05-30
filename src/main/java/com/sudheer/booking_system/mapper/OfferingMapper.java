package com.sudheer.booking_system.mapper;

import com.sudheer.booking_system.dto.OfferingDTO;
import com.sudheer.booking_system.entity.Course;
import com.sudheer.booking_system.entity.Offering;
import org.springframework.stereotype.Component;

@Component
public class OfferingMapper {

    // DTO -> Entity
    public static Offering toEntity(
            OfferingDTO dto,
            Course course
    ) {
        Offering offering = new Offering();

        offering.setBatchName(dto.getBatchName());
        offering.setTeacherId(dto.getTeacherId()); // FIXED
        offering.setCourse(course);

        return offering;
    }

    // Entity -> DTO
    public static OfferingDTO toDTO(Offering offering) {

        OfferingDTO dto = new OfferingDTO();

        dto.setId(offering.getId());
        dto.setBatchName(offering.getBatchName());
        dto.setTeacherId(offering.getTeacherId()); // FIXED

        if (offering.getCourse() != null) {
            dto.setCourseId(
                    offering.getCourse().getId()
            );
        }

        return dto;
    }
}