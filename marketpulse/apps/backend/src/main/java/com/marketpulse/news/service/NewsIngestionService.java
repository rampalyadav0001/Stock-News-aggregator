package com.marketpulse.news.service;

import com.marketpulse.common.metrics.MarketPulseMetrics;
import com.marketpulse.market.repository.MarketRepository;
import com.marketpulse.news.deduplication.DeduplicationService;
import com.marketpulse.news.entity.News;
import com.marketpulse.news.provider.NewsProvider;
import com.marketpulse.news.repository.NewsRepository;
import com.marketpulse.ranking.service.RankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsIngestionService {
    private final List<NewsProvider> providers;
    private final NewsRepository newsRepository;
    private final MarketRepository marketRepository;
    private final RankingService rankingService;
    private final DeduplicationService deduplicationService;
    private final MarketPulseMetrics metrics;

    @Transactional
    public int ingest() {
        int saved = 0;
        for (NewsProvider provider : providers) {
            try {
                for (var item : provider.fetch()) {
                    String hash = deduplicationService.hashTitle(item.title());
                    if (newsRepository.existsByNormalizedHash(hash)) {
                        continue;
                    }
                    var market = marketRepository.findByCodeIgnoreCase(item.marketCode()).orElseThrow();
                    var ranking = rankingService.rank(item.title(), item.summary());
                    News news = new News();
                    news.setMarket(market);
                    news.setTitle(item.title());
                    news.setSummary(item.summary());
                    news.setUrl(item.url());
                    news.setImageUrl(item.imageUrl());
                    news.setPublishedAt(item.publishedAt() == null ? Instant.now() : item.publishedAt());
                    news.setNormalizedHash(hash);
                    news.setImpactScore(ranking.score());
                    news.setImpactLevel(ranking.level());
                    newsRepository.save(news);
                    saved++;
                }
            } catch (RuntimeException exception) {
                metrics.rssFailure(provider.providerKey());
            }
        }
        metrics.newsIngested(saved);
        return saved;
    }
}

