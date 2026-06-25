package com.marketpulse.watchlist.dto;

import jakarta.validation.constraints.NotBlank;

public record WatchlistRequest(@NotBlank String ticker, String market, String companyName) {
}

