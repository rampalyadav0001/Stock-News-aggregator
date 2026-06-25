package com.marketpulse.watchlist.repository;

import com.marketpulse.watchlist.entity.WatchlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WatchlistRepository extends JpaRepository<WatchlistItem, UUID> {
    void deleteByUserIdAndTickerIgnoreCase(UUID userId, String ticker);
}

