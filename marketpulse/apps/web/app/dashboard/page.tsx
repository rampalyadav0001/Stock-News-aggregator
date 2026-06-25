import { MarketSelector } from "@/components/market-selector";
import { NewsFeed } from "@/components/news-feed";
import { TrendingStocks } from "@/components/trending-stocks";

export default function DashboardPage() {
  return (
    <main className="mx-auto grid max-w-7xl gap-6 px-4 py-8 lg:grid-cols-[1fr_320px]">
      <section>
        <div className="mb-6 flex flex-wrap items-center justify-between gap-4">
          <div>
            <h1 className="text-2xl font-bold">Impact-ranked news</h1>
            <p className="mt-1 text-sm text-slate-400">Sorted by market relevance, severity, and urgency.</p>
          </div>
          <MarketSelector />
        </div>
        <NewsFeed />
      </section>
      <TrendingStocks />
    </main>
  );
}

