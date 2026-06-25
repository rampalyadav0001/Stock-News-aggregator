package com.marketpulse.news.service;

import com.marketpulse.news.dto.NewsResponse;
import com.marketpulse.news.dto.TrendingStockResponse;
import com.marketpulse.news.mapper.NewsMapper;
import com.marketpulse.news.repository.NewsRepository;
import com.marketpulse.news.repository.StockMentionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NewsQueryService {
    private final NewsRepository newsRepository;
    private final StockMentionRepository stockMentionRepository;
    private final NewsMapper newsMapper;

    public Page<NewsResponse> feed(String market, Pageable pageable) {
        return newsRepository.findFeed(market, pageable).map(newsMapper::toResponse);
    }

    public NewsResponse get(UUID id) {
        return newsRepository.findById(id).map(newsMapper::toResponse).orElseThrow();
    }

    public List<TrendingStockResponse> trending() {
        return stockMentionRepository.findTrending();
    }
}

