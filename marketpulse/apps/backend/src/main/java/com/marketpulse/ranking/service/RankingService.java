package com.marketpulse.ranking.service;

import com.marketpulse.ranking.dto.RankingResult;

public interface RankingService {
    RankingResult rank(String title, String summary);
}

