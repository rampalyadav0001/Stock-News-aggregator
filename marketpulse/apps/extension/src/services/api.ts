import { apiBaseUrl } from "@marketpulse/shared";
import type { MarketCode, NewsItem, Page, TrendingStock } from "@marketpulse/types";

export async function getTopNews(market: MarketCode): Promise<NewsItem[]> {
  const response = await fetch(`${apiBaseUrl}/api/v1/news?market=${market}&size=5&sort=impactScore,desc`);
  if (!response.ok) {
    throw new Error("Unable to load news");
  }
  const page = (await response.json()) as Page<NewsItem>;
  return page.content;
}

export async function getTrendingStocks(): Promise<TrendingStock[]> {
  const response = await fetch(`${apiBaseUrl}/api/v1/trending`);
  if (!response.ok) {
    throw new Error("Unable to load trending stocks");
  }
  return response.json();
}

