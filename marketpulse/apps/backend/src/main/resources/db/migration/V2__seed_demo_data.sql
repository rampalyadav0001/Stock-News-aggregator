INSERT INTO news_source (market_id, name, provider_key, feed_url)
SELECT id, 'Yahoo Finance', 'yahoo-finance', 'https://finance.yahoo.com/rss/topstories'
FROM market
WHERE code = 'US'
ON CONFLICT DO NOTHING;

INSERT INTO news_source (market_id, name, provider_key, feed_url)
SELECT id, 'Economic Times Markets', 'economic-times', 'https://economictimes.indiatimes.com/markets/rssfeeds/1977021501.cms'
FROM market
WHERE code = 'INDIA'
ON CONFLICT DO NOTHING;

INSERT INTO news_source (market_id, name, provider_key, feed_url)
SELECT id, 'CoinDesk', 'coindesk', 'https://www.coindesk.com/arc/outboundfeeds/rss/'
FROM market
WHERE code = 'CRYPTO'
ON CONFLICT DO NOTHING;

INSERT INTO news (market_id, source_id, title, summary, url, published_at, normalized_hash, impact_score, impact_level)
SELECT m.id, ns.id,
       'Fed signals interest rate path shift before market open',
       'Policy-sensitive sectors moved in premarket trading after fresh commentary suggested a changed rate path.',
       'https://example.com/fed-rate-path',
       now() - interval '20 minutes',
       encode(digest('fed signals interest rate path shift before market open', 'sha256'), 'hex'),
       92,
       'CRITICAL'
FROM market m
JOIN news_source ns ON ns.market_id = m.id AND ns.provider_key = 'yahoo-finance'
WHERE m.code = 'US'
ON CONFLICT (normalized_hash) DO NOTHING;

INSERT INTO news (market_id, source_id, title, summary, url, published_at, normalized_hash, impact_score, impact_level)
SELECT m.id, ns.id,
       'Large-cap tech beats earnings and raises guidance',
       'The company topped earnings expectations and lifted full-year revenue guidance, pulling semiconductor peers higher.',
       'https://example.com/tech-earnings-guidance',
       now() - interval '45 minutes',
       encode(digest('large-cap tech beats earnings and raises guidance', 'sha256'), 'hex'),
       74,
       'HIGH'
FROM market m
JOIN news_source ns ON ns.market_id = m.id AND ns.provider_key = 'yahoo-finance'
WHERE m.code = 'US'
ON CONFLICT (normalized_hash) DO NOTHING;

INSERT INTO news (market_id, source_id, title, summary, url, published_at, normalized_hash, impact_score, impact_level)
SELECT m.id, ns.id,
       'Bank stocks rise as RBI liquidity measures support lenders',
       'Indian financials gained after liquidity measures eased funding concerns across large private banks.',
       'https://example.com/rbi-liquidity-banks',
       now() - interval '35 minutes',
       encode(digest('bank stocks rise as rbi liquidity measures support lenders', 'sha256'), 'hex'),
       67,
       'HIGH'
FROM market m
JOIN news_source ns ON ns.market_id = m.id AND ns.provider_key = 'economic-times'
WHERE m.code = 'INDIA'
ON CONFLICT (normalized_hash) DO NOTHING;

INSERT INTO news (market_id, source_id, title, summary, url, published_at, normalized_hash, impact_score, impact_level)
SELECT m.id, ns.id,
       'Crypto exchange expands institutional custody after ETF inflows',
       'Digital assets traded higher as institutional custody demand tracked new ETF inflows.',
       'https://example.com/crypto-custody-etf',
       now() - interval '55 minutes',
       encode(digest('crypto exchange expands institutional custody after etf inflows', 'sha256'), 'hex'),
       48,
       'MEDIUM'
FROM market m
JOIN news_source ns ON ns.market_id = m.id AND ns.provider_key = 'coindesk'
WHERE m.code = 'CRYPTO'
ON CONFLICT (normalized_hash) DO NOTHING;

INSERT INTO stock_mention (news_id, ticker, company_name, mention_count)
SELECT n.id, 'NVDA', 'NVIDIA Corporation', 3
FROM news n
WHERE n.normalized_hash = encode(digest('large-cap tech beats earnings and raises guidance', 'sha256'), 'hex')
ON CONFLICT DO NOTHING;

INSERT INTO stock_mention (news_id, ticker, company_name, mention_count)
SELECT n.id, 'AAPL', 'Apple Inc.', 2
FROM news n
WHERE n.normalized_hash = encode(digest('fed signals interest rate path shift before market open', 'sha256'), 'hex')
ON CONFLICT DO NOTHING;

INSERT INTO stock_mention (news_id, ticker, company_name, mention_count)
SELECT n.id, 'HDFCBANK', 'HDFC Bank', 4
FROM news n
WHERE n.normalized_hash = encode(digest('bank stocks rise as rbi liquidity measures support lenders', 'sha256'), 'hex')
ON CONFLICT DO NOTHING;

INSERT INTO stock_mention (news_id, ticker, company_name, mention_count)
SELECT n.id, 'BTC', 'Bitcoin', 5
FROM news n
WHERE n.normalized_hash = encode(digest('crypto exchange expands institutional custody after etf inflows', 'sha256'), 'hex')
ON CONFLICT DO NOTHING;
