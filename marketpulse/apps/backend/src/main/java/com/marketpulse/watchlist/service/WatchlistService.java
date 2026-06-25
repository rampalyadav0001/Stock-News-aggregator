package com.marketpulse.watchlist.service;

import com.marketpulse.analytics.dto.AnalyticsEventRequest;
import com.marketpulse.analytics.service.AnalyticsService;
import com.marketpulse.market.repository.MarketRepository;
import com.marketpulse.watchlist.dto.WatchlistRequest;
import com.marketpulse.watchlist.entity.WatchlistItem;
import com.marketpulse.watchlist.repository.WatchlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WatchlistService {
    private final WatchlistRepository repository;
    private final MarketRepository marketRepository;
    private final AnalyticsService analyticsService;

    public WatchlistItem add(UUID userId, WatchlistRequest request) {
        WatchlistItem item = new WatchlistItem();
        item.setUserId(userId);
        item.setTicker(request.ticker().toUpperCase());
        item.setCompanyName(request.companyName());
        if (request.market() != null) {
            marketRepository.findByCodeIgnoreCase(request.market()).ifPresent(item::setMarket);
        }
        WatchlistItem saved = repository.save(item);
        analyticsService.track(new AnalyticsEventRequest("WATCHLIST_ADDED", request.market(), null, request.ticker(), Map.of()));
        return saved;
    }

    @Transactional
    public void delete(UUID userId, String ticker) {
        repository.deleteByUserIdAndTickerIgnoreCase(userId, ticker);
    }
}

