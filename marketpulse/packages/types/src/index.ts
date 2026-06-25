export type MarketCode = "US" | "INDIA" | "CRYPTO";

export type ImpactLevel = "LOW" | "MEDIUM" | "HIGH" | "CRITICAL";

export interface NewsItem {
  id: string;
  market: MarketCode;
  source: string | null;
  title: string;
  summary: string | null;
  url: string;
  imageUrl: string | null;
  publishedAt: string;
  impactScore: number;
  impactLevel: ImpactLevel;
}

export interface Page<T> {
  content: T[];
  number: number;
  size: number;
  totalElements: number;
  totalPages: number;
}

export interface TrendingStock {
  ticker: string;
  mentions: number;
  averageImpactScore: number;
}

export interface AnalyticsEventRequest {
  eventType: "NEWS_CLICKED" | "NEWS_VIEWED" | "MARKET_CHANGED" | "WATCHLIST_ADDED" | "EXTENSION_OPENED";
  marketCode?: MarketCode;
  newsId?: string;
  ticker?: string;
  metadata?: Record<string, unknown>;
}

