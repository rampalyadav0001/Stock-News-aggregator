package com.marketpulse.news.repository;

import com.marketpulse.news.dto.TrendingStockResponse;
import com.marketpulse.news.entity.StockMention;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface StockMentionRepository extends JpaRepository<StockMention, UUID> {
    @Query("""
            select new com.marketpulse.news.dto.TrendingStockResponse(sm.ticker, count(sm.id), avg(n.impactScore))
            from StockMention sm join sm.news n
            group by sm.ticker
            order by count(sm.id) desc, avg(n.impactScore) desc
            """)
    List<TrendingStockResponse> findTrending();
}
