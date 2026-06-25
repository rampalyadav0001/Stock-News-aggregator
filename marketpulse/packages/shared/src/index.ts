import type { AnalyticsEventRequest, MarketCode, NewsItem, Page, TrendingStock } from "@marketpulse/types";

export const markets: Array<{ code: MarketCode; label: string }> = [
  { code: "US", label: "US" },
  { code: "INDIA", label: "India" },
  { code: "CRYPTO", label: "Crypto" }
];

const runtimeEnv = (globalThis as { process?: { env?: Record<string, string | undefined> } }).process?.env;

export const apiBaseUrl = runtimeEnv?.NEXT_PUBLIC_API_URL ?? "http://localhost:8080";

export async function fetchNews(market: MarketCode): Promise<Page<NewsItem>> {
  const response = await fetch(`${apiBaseUrl}/api/v1/news?market=${market}&sort=impactScore,desc`);
  if (!response.ok) {
    throw new Error("Failed to fetch news");
  }
  return response.json();
}

export async function fetchTrending(): Promise<TrendingStock[]> {
  const response = await fetch(`${apiBaseUrl}/api/v1/trending`);
  if (!response.ok) {
    throw new Error("Failed to fetch trending stocks");
  }
  return response.json();
}

export async function trackEvent(event: AnalyticsEventRequest): Promise<void> {
  await fetch(`${apiBaseUrl}/api/v1/events`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(event)
  });
}
