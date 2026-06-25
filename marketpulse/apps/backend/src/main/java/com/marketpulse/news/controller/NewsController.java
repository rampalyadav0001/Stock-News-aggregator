package com.marketpulse.news.controller;

import com.marketpulse.news.dto.NewsResponse;
import com.marketpulse.news.dto.TrendingStockResponse;
import com.marketpulse.news.service.NewsQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class NewsController {
    private final NewsQueryService newsQueryService;

    @GetMapping("/news")
    public Page<NewsResponse> news(
            @RequestParam(required = false) String market,
            @PageableDefault(sort = "impactScore", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return newsQueryService.feed(market, pageable);
    }

    @GetMapping("/news/{id}")
    public NewsResponse newsById(@PathVariable UUID id) {
        return newsQueryService.get(id);
    }

    @GetMapping("/trending")
    public List<TrendingStockResponse> trending() {
        return newsQueryService.trending();
    }
}

