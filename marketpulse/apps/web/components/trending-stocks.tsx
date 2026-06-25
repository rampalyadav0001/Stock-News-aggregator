"use client";

import { fetchTrending } from "@marketpulse/shared";
import { useQuery } from "@tanstack/react-query";

export function TrendingStocks() {
  const { data, isLoading } = useQuery({ queryKey: ["trending"], queryFn: fetchTrending });

  return (
    <aside className="rounded-lg border border-white/10 bg-white/[0.04] p-4">
      <h2 className="text-sm font-semibold uppercase tracking-wide text-slate-300">Trending Stocks</h2>
      <div className="mt-4 grid gap-3">
        {isLoading ? <span className="text-sm text-slate-500">Loading...</span> : null}
        {(data ?? []).map((stock) => (
          <div key={stock.ticker} className="flex items-center justify-between rounded-md bg-white/[0.04] px-3 py-2">
            <span className="font-semibold">{stock.ticker}</span>
            <span className="text-sm text-slate-300">{stock.mentions} mentions</span>
          </div>
        ))}
      </div>
    </aside>
  );
}

