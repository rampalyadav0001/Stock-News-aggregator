package com.marketpulse.market.repository;

import com.marketpulse.market.entity.Market;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MarketRepository extends JpaRepository<Market, UUID> {
    Optional<Market> findByCodeIgnoreCase(String code);
}

