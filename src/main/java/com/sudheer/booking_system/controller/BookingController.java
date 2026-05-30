package com.sudheer.booking_system.controller;

import com.sudheer.booking_system.dto.*;
import com.sudheer.booking_system.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // CREATE BOOKING
    @PostMapping
    public ApiResponse<BookingResponseDTO> bookOffering(@RequestBody BookingRequestDTO dto) {

        return ApiResponse.<BookingResponseDTO>builder()
                .success(true)
                .message("Booking created successfully")
                .data(bookingService.bookOffering(dto))
                .build();
    }

    // GET BOOKINGS BY PARENT (MISSING EARLIER — FIXED NOW)
    @GetMapping("/{parentId}")
    public ApiResponse<List<BookingResponseDTO>> getBookings(@PathVariable Long parentId) {

        return ApiResponse.<List<BookingResponseDTO>>builder()
                .success(true)
                .message("Bookings fetched successfully")
                .data(bookingService.getBookingsByParentId(parentId))
                .build();
    }
}