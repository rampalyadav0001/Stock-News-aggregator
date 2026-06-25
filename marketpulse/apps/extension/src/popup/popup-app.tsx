import { useEffect, useState } from "react";
import { ExternalLink, RefreshCcw } from "lucide-react";
import type { NewsItem, TrendingStock } from "@marketpulse/types";
import { MarketSelect } from "../components/market-select";
import { useMarket } from "../hooks/use-market";
import { getTopNews, getTrendingStocks } from "../services/api";

export function PopupApp() {
  const { market, setMarket } = useMarket();
  const [news, setNews] = useState<NewsItem[]>([]);
  const [trending, setTrending] = useState<TrendingStock[]>([]);
  const [loading, setLoading] = useState(false);

  async function refresh() {
    setLoading(true);
    try {
      const [nextNews, nextTrending] = await Promise.all([getTopNews(market), getTrendingStocks()]);
      setNews(nextNews);
      setTrending(nextTrending.slice(0, 5));
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    void refresh();
  }, [market]);

  return (
    <main className="shell">
      <div className="topbar">
        <div className="brand">MarketPulse</div>
        <MarketSelect value={market} onChange={setMarket} />
      </div>
      <div className="section row">
        <button className="button" onClick={refresh} disabled={loading}>
          <RefreshCcw size={14} /> Refresh
        </button>
        <button className="button primary" onClick={() => chrome.tabs.create({ url: "http://localhost:3000/dashboard" })}>
          Dashboard
        </button>
      </div>
      <section className="section">
        <h2>Top impact news</h2>
        {news.map((item) => (
          <article className="article" key={item.id}>
            <a href={item.url} target="_blank" rel="noreferrer">
              <span className="badge">{item.impactLevel} {item.impactScore}</span>
              <div className="title">{item.title}</div>
              <div className="muted">{item.source}</div>
            </a>
          </article>
        ))}
      </section>
      <section className="section">
        <h2>Trending stocks</h2>
        {trending.map((stock) => (
          <div className="ticker row" key={stock.ticker}>
            <strong>{stock.ticker}</strong>
            <span className="muted">{stock.mentions} mentions</span>
          </div>
        ))}
      </section>
      <ExternalLink size={0} aria-hidden />
    </main>
  );
}

