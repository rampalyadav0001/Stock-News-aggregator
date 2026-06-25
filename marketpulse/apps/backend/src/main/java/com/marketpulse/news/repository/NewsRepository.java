package com.marketpulse.news.repository;

import com.marketpulse.news.entity.News;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface NewsRepository extends JpaRepository<News, UUID> {
    boolean existsByNormalizedHash(String normalizedHash);

    Optional<News> findByNormalizedHash(String normalizedHash);

    @Query("""
            select n from News n
            where (:market is null or lower(n.market.code) = lower(:market))
            """)
    Page<News> findFeed(@Param("market") String market, Pageable pageable);
}

