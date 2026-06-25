package com.marketpulse.analytics.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.marketpulse.analytics.dto.AnalyticsEventRequest;
import com.marketpulse.analytics.entity.AnalyticsEvent;
import com.marketpulse.analytics.repository.AnalyticsEventRepository;
import com.marketpulse.common.metrics.MarketPulseMetrics;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService {
    private final AnalyticsEventRepository repository;
    private final ObjectMapper objectMapper;
    private final MarketPulseMetrics metrics;

    public void track(AnalyticsEventRequest request) {
        AnalyticsEvent event = new AnalyticsEvent();
        event.setEventType(request.eventType());
        event.setMarketCode(request.marketCode());
        event.setNewsId(request.newsId());
        event.setTicker(request.ticker());
        event.setMetadata(toJson(request.metadata()));
        repository.save(event);
        if ("NEWS_CLICKED".equals(request.eventType())) {
            metrics.newsClick();
        }
    }

    private String toJson(Object metadata) {
        try {
            return objectMapper.writeValueAsString(metadata == null ? java.util.Map.of() : metadata);
        } catch (JsonProcessingException exception) {
            return "{}";
        }
    }
}

