package com.sudheer.booking_system.service;

import com.sudheer.booking_system.dto.SessionDTO;
import com.sudheer.booking_system.entity.Offering;
import com.sudheer.booking_system.entity.Session;
import com.sudheer.booking_system.exception.ResourceNotFoundException;
import com.sudheer.booking_system.repository.OfferingRepository;
import com.sudheer.booking_system.repository.SessionRepository;
import com.sudheer.booking_system.util.TimezoneUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final OfferingRepository offeringRepository;

    public SessionService(SessionRepository sessionRepository,
                          OfferingRepository offeringRepository) {
        this.sessionRepository = sessionRepository;
        this.offeringRepository = offeringRepository;
    }

    // CREATE SESSION
    public SessionDTO createSession(Long offeringId, Session session) {

        Offering offering = offeringRepository.findById(offeringId)
                .orElseThrow(() -> new ResourceNotFoundException("Offering not found"));

        session.setOffering(offering);

        Session saved = sessionRepository.save(session);

        return mapToDTO(saved);
    }

    // GET SESSIONS BY OFFERING (TIMEZONE FIX HERE 🔥)
    public List<SessionDTO> getSessionsByOffering(Long offeringId) {

        List<Session> sessions = sessionRepository.findByOffering_Id(offeringId);

        return sessions.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // CLEAN MAPPER WITH TIMEZONE CONVERSION
    private SessionDTO mapToDTO(Session session) {

        SessionDTO dto = new SessionDTO();

        dto.setId(session.getId());
        dto.setOfferingId(session.getOffering().getId());

        // 🔥 TIMEZONE CONVERSION FIX
        dto.setStartTime(
                TimezoneUtil.toUserTimeZone(session.getStartTime(), "Asia/Kolkata")
        );

        dto.setEndTime(
                TimezoneUtil.toUserTimeZone(session.getEndTime(), "Asia/Kolkata")
        );

        return dto;
    }
}