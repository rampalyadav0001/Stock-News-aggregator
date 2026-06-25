package com.marketpulse.watchlist.controller;

import com.marketpulse.watchlist.dto.WatchlistRequest;
import com.marketpulse.watchlist.entity.WatchlistItem;
import com.marketpulse.watchlist.service.WatchlistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/watchlist")
public class WatchlistController {
    private final WatchlistService watchlistService;

    @PostMapping
    public WatchlistItem add(@Valid @RequestBody WatchlistRequest request) {
        return watchlistService.add(UUID.randomUUID(), request);
    }

    @DeleteMapping("/{ticker}")
    public void delete(@PathVariable String ticker) {
        watchlistService.delete(UUID.randomUUID(), ticker);
    }
}

