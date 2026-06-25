package com.marketpulse.watchlist.entity;

import com.marketpulse.market.entity.Market;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "watchlist")
public class WatchlistItem {
    @Id
    private UUID id = UUID.randomUUID();
    private UUID userId;
    @ManyToOne(fetch = FetchType.LAZY)
    private Market market;
    @Column(nullable = false, length = 24)
    private String ticker;
    private String companyName;
    @Column(nullable = false)
    private Instant createdAt = Instant.now();
}

