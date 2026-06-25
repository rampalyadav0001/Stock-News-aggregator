package com.marketpulse.news.dto;

import com.marketpulse.news.entity.ImpactLevel;

import java.time.Instant;
import java.util.UUID;

public record NewsResponse(
        UUID id,
        String market,
        String source,
        String title,
        String summary,
        String url,
        String imageUrl,
        Instant publishedAt,
        int impactScore,
        ImpactLevel impactLevel
) {
}

