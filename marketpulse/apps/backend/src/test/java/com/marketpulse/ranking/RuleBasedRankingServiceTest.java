package com.marketpulse.ranking;

import com.marketpulse.news.entity.ImpactLevel;
import com.marketpulse.ranking.service.RuleBasedRankingService;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RuleBasedRankingServiceTest {
    private final RuleBasedRankingService service = new RuleBasedRankingService();

    @Test
    void ranksHighImpactKeywords() {
        var result = service.rank("Fed announces interest rate guidance", "Markets react");
        assertThat(result.score()).isGreaterThanOrEqualTo(50);
        assertThat(result.level()).isIn(ImpactLevel.HIGH, ImpactLevel.CRITICAL);
    }
}

