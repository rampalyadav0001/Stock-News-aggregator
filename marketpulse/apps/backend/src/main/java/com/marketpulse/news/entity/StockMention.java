package com.marketpulse.news.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Entity
public class StockMention {
    @Id
    private UUID id = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private News news;

    @Column(nullable = false, length = 24)
    private String ticker;

    @Column(length = 160)
    private String companyName;

    @Column(nullable = false)
    private int mentionCount = 1;

    private BigDecimal sentimentScore;
}

