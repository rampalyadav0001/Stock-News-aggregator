package com.marketpulse.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "user_preferences")
public class UserPreference {
    @Id
    private UUID id = UUID.randomUUID();
    private UUID userId;
    @Column(nullable = false, length = 20)
    private String defaultMarket = "US";
    @Column(nullable = false)
    private boolean darkMode = true;
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();
}

