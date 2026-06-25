# Modular Monolith

MarketPulse uses one Spring Boot deployable with module packages:

- `auth`
- `user`
- `news`
- `market`
- `ranking`
- `analytics`
- `watchlist`
- `common`

This avoids microservice overhead while preserving clear ownership boundaries. Each module owns its controllers, services, repositories, entities, DTOs, and mappers. Cross-module calls go through services or repositories only where the MVP requires it.

## Future AI Ranking

`RankingService` is an interface. The active implementation is `RuleBasedRankingService`; a future `AiRankingService` can be introduced using the same `RankingResult` contract.

## Ingestion

`NewsProvider` abstracts source integrations. RSS and paid APIs can be added as provider implementations without changing ingestion orchestration.

