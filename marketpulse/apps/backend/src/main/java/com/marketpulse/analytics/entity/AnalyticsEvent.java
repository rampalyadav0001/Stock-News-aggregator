package com.marketpulse.analytics.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "analytics_event")
public class AnalyticsEvent {
    @Id
    private UUID id = UUID.randomUUID();
    private UUID userId;
    private UUID newsId;
    @Column(nullable = false, length = 40)
    private String eventType;
    private String marketCode;
    private String ticker;
    @Column(nullable = false, columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String metadata = "{}";
    @Column(nullable = false)
    private Instant createdAt = Instant.now();
}
