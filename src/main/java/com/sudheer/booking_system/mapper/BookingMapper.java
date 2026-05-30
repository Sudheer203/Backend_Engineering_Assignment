package com.sudheer.booking_system.mapper;

import com.sudheer.booking_system.dto.BookingResponseDTO;
import com.sudheer.booking_system.entity.Booking;

public class BookingMapper {

    public static BookingResponseDTO toDTO(Booking booking) {

        if (booking == null) {
            return null;
        }

        return BookingResponseDTO.builder()
                .bookingId(booking.getId())
                .offeringId(booking.getOffering().getId())
                .parentId(booking.getParentId())
                .bookedAt(booking.getBookedAt())
                .build();
    }
}