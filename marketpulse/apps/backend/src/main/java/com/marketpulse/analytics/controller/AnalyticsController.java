package com.marketpulse.analytics.controller;

import com.marketpulse.analytics.dto.AnalyticsEventRequest;
import com.marketpulse.analytics.service.AnalyticsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/events")
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void track(@Valid @RequestBody AnalyticsEventRequest request) {
        analyticsService.track(request);
    }
}

