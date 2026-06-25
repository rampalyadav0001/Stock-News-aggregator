package com.marketpulse.news.dto;

public record TrendingStockResponse(String ticker, long mentions, double averageImpactScore) {
}

