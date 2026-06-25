package com.marketpulse.news.entity;

import com.marketpulse.common.entity.AuditableEntity;
import com.marketpulse.market.entity.Market;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "news")
public class News extends AuditableEntity {
    @Id
    private UUID id = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Market market;

    @ManyToOne(fetch = FetchType.LAZY)
    private NewsSource source;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "text")
    private String summary;

    @Column(nullable = false)
    private String url;

    private String imageUrl;
    private String author;

    @Column(nullable = false)
    private Instant publishedAt;

    @Column(nullable = false, length = 64, unique = true)
    private String normalizedHash;

    @Column(nullable = false)
    private int impactScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ImpactLevel impactLevel;
}

