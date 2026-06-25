package com.marketpulse.news.provider;

import java.time.Instant;

public record NormalizedNewsItem(
        String marketCode,
        String sourceName,
        String title,
        String summary,
        String url,
        String imageUrl,
        Instant publishedAt
) {
}

