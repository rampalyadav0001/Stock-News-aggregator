# MarketPulse MVP Requirements

## Markets

Users can select US, India, or Crypto markets.

## Ranking

News is sorted by `impactScore` descending. The first ranking implementation is rule-based and is isolated behind `RankingService` for future AI replacement.

## Clients

The web app and Chrome extension both use the same REST API and shared TypeScript contracts.

## Analytics

The MVP tracks market changes, article views, article clicks, watchlist additions, and extension opens.

