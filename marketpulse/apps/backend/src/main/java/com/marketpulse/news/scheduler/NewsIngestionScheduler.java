package com.marketpulse.news.scheduler;

import com.marketpulse.news.service.NewsIngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "marketpulse.ingestion", name = "enabled", havingValue = "true", matchIfMissing = true)
public class NewsIngestionScheduler {
    private final NewsIngestionService ingestionService;

    @Scheduled(fixedDelayString = "${marketpulse.ingestion.fixed-delay-ms:300000}")
    public void run() {
        ingestionService.ingest();
    }

    @EventListener(ApplicationReadyEvent.class)
    public void runOnStartup() {
        ingestionService.ingest();
    }
}
