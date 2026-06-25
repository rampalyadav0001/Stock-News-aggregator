CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    display_name VARCHAR(120) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT chk_users_role CHECK (role IN ('USER', 'ADMIN'))
);

CREATE TABLE market (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(80) NOT NULL,
    currency VARCHAR(12) NOT NULL,
    timezone VARCHAR(80) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE news_source (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    market_id UUID REFERENCES market(id),
    name VARCHAR(120) NOT NULL,
    provider_key VARCHAR(80) NOT NULL,
    feed_url TEXT NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uq_news_source_provider_feed UNIQUE (provider_key, feed_url)
);

CREATE TABLE news (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    market_id UUID NOT NULL REFERENCES market(id),
    source_id UUID REFERENCES news_source(id),
    title TEXT NOT NULL,
    summary TEXT,
    url TEXT NOT NULL,
    image_url TEXT,
    author VARCHAR(180),
    published_at TIMESTAMPTZ NOT NULL,
    normalized_hash CHAR(64) NOT NULL,
    impact_score INTEGER NOT NULL DEFAULT 0,
    impact_level VARCHAR(20) NOT NULL DEFAULT 'LOW',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT chk_news_impact_score CHECK (impact_score BETWEEN 0 AND 100),
    CONSTRAINT chk_news_impact_level CHECK (impact_level IN ('LOW', 'MEDIUM', 'HIGH', 'CRITICAL')),
    CONSTRAINT uq_news_hash UNIQUE (normalized_hash)
);

CREATE TABLE stock_mention (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    news_id UUID NOT NULL REFERENCES news(id) ON DELETE CASCADE,
    ticker VARCHAR(24) NOT NULL,
    company_name VARCHAR(160),
    mention_count INTEGER NOT NULL DEFAULT 1,
    sentiment_score NUMERIC(5,2),
    CONSTRAINT uq_stock_mention_news_ticker UNIQUE (news_id, ticker)
);

CREATE TABLE user_preferences (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
    default_market VARCHAR(20) NOT NULL DEFAULT 'US',
    dark_mode BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE watchlist (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    market_id UUID REFERENCES market(id),
    ticker VARCHAR(24) NOT NULL,
    company_name VARCHAR(160),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uq_watchlist_user_ticker UNIQUE (user_id, ticker)
);

CREATE TABLE analytics_event (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id) ON DELETE SET NULL,
    event_type VARCHAR(40) NOT NULL,
    market_code VARCHAR(20),
    news_id UUID REFERENCES news(id) ON DELETE SET NULL,
    ticker VARCHAR(24),
    metadata JSONB NOT NULL DEFAULT '{}'::jsonb,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT chk_analytics_event_type CHECK (event_type IN ('NEWS_CLICKED', 'NEWS_VIEWED', 'MARKET_CHANGED', 'WATCHLIST_ADDED', 'EXTENSION_OPENED'))
);

CREATE INDEX idx_news_market_score_published ON news (market_id, impact_score DESC, published_at DESC);
CREATE INDEX idx_news_published ON news (published_at DESC);
CREATE INDEX idx_stock_mention_ticker ON stock_mention (ticker);
CREATE INDEX idx_watchlist_user ON watchlist (user_id);
CREATE INDEX idx_analytics_event_type_created ON analytics_event (event_type, created_at DESC);

INSERT INTO market (code, name, currency, timezone) VALUES
('US', 'United States', 'USD', 'America/New_York'),
('INDIA', 'India', 'INR', 'Asia/Kolkata'),
('CRYPTO', 'Crypto', 'USD', 'UTC');

