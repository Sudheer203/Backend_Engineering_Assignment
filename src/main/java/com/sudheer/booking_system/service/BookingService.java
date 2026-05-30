package com.sudheer.booking_system.service;

import com.sudheer.booking_system.dto.BookingRequestDTO;
import com.sudheer.booking_system.dto.BookingResponseDTO;
import com.sudheer.booking_system.entity.Booking;
import com.sudheer.booking_system.entity.Offering;
import com.sudheer.booking_system.entity.Session;
import com.sudheer.booking_system.exception.BookingConflictException;
import com.sudheer.booking_system.exception.ResourceNotFoundException;
import com.sudheer.booking_system.repository.BookingRepository;
import com.sudheer.booking_system.repository.OfferingRepository;
import com.sudheer.booking_system.repository.SessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final SessionRepository sessionRepository;
    private final OfferingRepository offeringRepository;

    public BookingService(BookingRepository bookingRepository,
                          SessionRepository sessionRepository,
                          OfferingRepository offeringRepository) {
        this.bookingRepository = bookingRepository;
        this.sessionRepository = sessionRepository;
        this.offeringRepository = offeringRepository;
    }
    public List<BookingResponseDTO> getBookingsByParentId(Long parentId) {

        List<Booking> bookings = bookingRepository.findByParentId(parentId);

        return bookings.stream().map(b ->
                BookingResponseDTO.builder()
                        .bookingId(b.getId())
                        .offeringId(b.getOffering().getId())
                        .parentId(b.getParentId())
                        .bookedAt(b.getBookedAt())
                        .build()
        ).toList();
    }

    @Transactional
    public BookingResponseDTO bookOffering(BookingRequestDTO dto) {

        Offering offering = offeringRepository.findById(dto.getOfferingId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Offering not found"));

        List<Session> newSessions =
                sessionRepository.findByOffering_Id(dto.getOfferingId());

        List<Booking> existingBookings =
                bookingRepository.findByParentId(dto.getParentId());

        for (Booking booking : existingBookings) {

            List<Session> bookedSessions =
                    sessionRepository.findByOffering_Id(booking.getOffering().getId());

            for (Session existing : bookedSessions) {
                for (Session newS : newSessions) {

                    boolean overlap =
                            existing.getStartTime().isBefore(newS.getEndTime()) &&
                                    newS.getStartTime().isBefore(existing.getEndTime());

                    if (overlap) {
                        throw new BookingConflictException(
                                "Schedule conflict detected"
                        );
                    }
                }
            }
        }

        Booking booking = new Booking();
        booking.setParentId(dto.getParentId());
        booking.setOffering(offering);
        booking.setBookedAt(ZonedDateTime.now());

        Booking saved = bookingRepository.save(booking);

        return BookingResponseDTO.builder()
                .bookingId(saved.getId())
                .offeringId(offering.getId())
                .parentId(dto.getParentId())
                .bookedAt(saved.getBookedAt())
                .build();
    }
}