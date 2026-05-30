package com.sudheer.booking_system.controller;

import com.sudheer.booking_system.dto.ApiResponse;
import com.sudheer.booking_system.dto.OfferingDTO;
import com.sudheer.booking_system.service.OfferingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/offerings")
public class OfferingController {

    private final OfferingService offeringService;

    public OfferingController(OfferingService offeringService) {
        this.offeringService = offeringService;
    }

    // CREATE OFFERING
    @PostMapping
    public ApiResponse<OfferingDTO> createOffering(@RequestBody OfferingDTO dto) {

        OfferingDTO created = offeringService.createOffering(dto);

        return new ApiResponse<>(
                true,
                "Offering created successfully",
                created
        );
    }

    // GET ALL OFFERINGS
    @GetMapping
    public ApiResponse<List<OfferingDTO>> getAllOfferings() {

        return new ApiResponse<>(
                true,
                "Offerings fetched successfully",
                offeringService.getAllOfferings()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<OfferingDTO> getOfferingById(@PathVariable Long id) {

        return new ApiResponse<>(
                true,
                "Offering fetched successfully",
                offeringService.getOfferingById(id)
        );
    }
}