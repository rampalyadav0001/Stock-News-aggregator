package com.marketpulse.analytics.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.Map;
import java.util.UUID;

public record AnalyticsEventRequest(
        @NotBlank String eventType,
        String marketCode,
        UUID newsId,
        String ticker,
        Map<String, Object> metadata
) {
}

