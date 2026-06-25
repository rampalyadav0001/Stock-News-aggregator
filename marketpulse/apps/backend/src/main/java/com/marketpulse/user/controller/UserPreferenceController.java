package com.marketpulse.user.controller;

import com.marketpulse.user.dto.PreferenceRequest;
import com.marketpulse.user.entity.UserPreference;
import com.marketpulse.user.service.UserPreferenceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/preferences")
public class UserPreferenceController {
    private final UserPreferenceService service;

    @PostMapping
    public UserPreference save(@Valid @RequestBody PreferenceRequest request) {
        return service.save(UUID.randomUUID(), request);
    }
}

