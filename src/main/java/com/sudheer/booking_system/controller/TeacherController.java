package com.sudheer.booking_system.controller;

import com.sudheer.booking_system.dto.ApiResponse;
import com.sudheer.booking_system.dto.OfferingDTO;
import com.sudheer.booking_system.service.OfferingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher/offerings")
public class TeacherController {

    private final OfferingService offeringService;

    public TeacherController(OfferingService offeringService) {
        this.offeringService = offeringService;
    }

    // CREATE ONLY
    @PostMapping
    public ApiResponse<OfferingDTO> createOffering(@RequestBody OfferingDTO dto) {

        OfferingDTO created = offeringService.createOffering(dto);

        return new ApiResponse<>(
                true,
                "Offering created successfully",
                created
        );
    }

    @GetMapping
    public List<OfferingDTO> getAll() {
        return offeringService.getAllOfferings();
    }

    @GetMapping("/{id}")
    public OfferingDTO getById(@PathVariable Long id) {
        return offeringService.getOfferingById(id);
    }

    // OPTIONAL: UPDATE (10/10 improvement)
    @PutMapping("/{id}")
    public ApiResponse<OfferingDTO> updateOffering(
            @PathVariable Long id,
            @RequestBody OfferingDTO dto) {

        OfferingDTO updated = offeringService.updateOffering(id, dto);

        return new ApiResponse<>(
                true,
                "Offering updated successfully",
                updated
        );
    }

    // OPTIONAL: DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteOffering(@PathVariable Long id) {

        offeringService.deleteOffering(id);

        return new ApiResponse<>(
                true,
                "Offering deleted successfully",
                "Deleted ID: " + id
        );
    }
}