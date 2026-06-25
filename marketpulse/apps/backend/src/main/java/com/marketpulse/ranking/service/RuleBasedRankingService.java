package com.marketpulse.ranking.service;

import com.marketpulse.news.entity.ImpactLevel;
import com.marketpulse.ranking.dto.RankingResult;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RuleBasedRankingService implements RankingService {
    private static final Map<String, Integer> KEYWORD_WEIGHTS = Map.ofEntries(
            Map.entry("fed", 20),
            Map.entry("interest rate", 22),
            Map.entry("earnings", 12),
            Map.entry("guidance", 14),
            Map.entry("bankruptcy", 35),
            Map.entry("acquisition", 24),
            Map.entry("merger", 24),
            Map.entry("layoffs", 15),
            Map.entry("investigation", 20)
    );

    @Override
    public RankingResult rank(String title, String summary) {
        String text = ((title == null ? "" : title) + " " + (summary == null ? "" : summary)).toLowerCase();
        int score = KEYWORD_WEIGHTS.entrySet().stream()
                .filter(entry -> text.contains(entry.getKey()))
                .mapToInt(Map.Entry::getValue)
                .sum();
        score = Math.min(100, Math.max(10, score));
        return new RankingResult(score, level(score));
    }

    private ImpactLevel level(int score) {
        if (score >= 80) {
            return ImpactLevel.CRITICAL;
        }
        if (score >= 55) {
            return ImpactLevel.HIGH;
        }
        if (score >= 25) {
            return ImpactLevel.MEDIUM;
        }
        return ImpactLevel.LOW;
    }
}
