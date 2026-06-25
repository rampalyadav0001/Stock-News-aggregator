package com.marketpulse.news.repository;

import com.marketpulse.news.entity.NewsSource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface NewsSourceRepository extends JpaRepository<NewsSource, UUID> {
    List<NewsSource> findByEnabledTrue();
}

