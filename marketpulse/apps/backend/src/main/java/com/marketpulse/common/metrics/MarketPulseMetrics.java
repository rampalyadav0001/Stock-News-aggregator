package com.marketpulse.common.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MarketPulseMetrics {
    private final MeterRegistry meterRegistry;

    public void newsIngested(int count) {
        Counter.builder("news_ingested").register(meterRegistry).increment(count);
    }

    public void rssFailure(String provider) {
        Counter.builder("rss_failures").tag("provider", provider).register(meterRegistry).increment();
    }

    public void newsClick() {
        Counter.builder("news_clicks").register(meterRegistry).increment();
    }
}

