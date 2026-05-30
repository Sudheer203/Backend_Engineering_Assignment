package com.sudheer.booking_system.controller;

import com.sudheer.booking_system.dto.ApiResponse;
import com.sudheer.booking_system.dto.SessionDTO;
import com.sudheer.booking_system.entity.Session;
import com.sudheer.booking_system.service.SessionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/offerings/{offeringId}/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping
    public SessionDTO createSession(@PathVariable Long offeringId,
                                    @RequestBody Session session) {
        return sessionService.createSession(offeringId, session);
    }

    @GetMapping
    public List<SessionDTO> getSessions(@PathVariable Long offeringId) {
        return sessionService.getSessionsByOffering(offeringId);
    }
}