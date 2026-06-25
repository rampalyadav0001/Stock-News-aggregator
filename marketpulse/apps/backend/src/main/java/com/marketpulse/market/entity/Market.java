package com.marketpulse.market.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
public class Market {
    @Id
    private UUID id = UUID.randomUUID();

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(nullable = false, length = 12)
    private String currency;

    @Column(nullable = false, length = 80)
    private String timezone;

    @Column(nullable = false)
    private boolean active = true;
}
