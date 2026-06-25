package com.marketpulse.user.service;

import com.marketpulse.user.dto.PreferenceRequest;
import com.marketpulse.user.entity.UserPreference;
import com.marketpulse.user.repository.UserPreferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserPreferenceService {
    private final UserPreferenceRepository repository;

    public UserPreference save(UUID userId, PreferenceRequest request) {
        UserPreference preference = repository.findByUserId(userId).orElseGet(UserPreference::new);
        preference.setUserId(userId);
        preference.setDefaultMarket(request.defaultMarket());
        preference.setDarkMode(request.darkMode());
        preference.setUpdatedAt(Instant.now());
        return repository.save(preference);
    }
}

