package com.marketpulse.ranking.dto;

import com.marketpulse.news.entity.ImpactLevel;

public record RankingResult(int score, ImpactLevel level) {
}

