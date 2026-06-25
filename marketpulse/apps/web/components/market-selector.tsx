"use client";

import { markets, trackEvent } from "@marketpulse/shared";
import type { MarketCode } from "@marketpulse/types";
import { useMarketStore } from "@/lib/store";

export function MarketSelector() {
  const market = useMarketStore((state) => state.market);
  const setMarket = useMarketStore((state) => state.setMarket);

  function select(next: MarketCode) {
    setMarket(next);
    void trackEvent({ eventType: "MARKET_CHANGED", marketCode: next });
  }

  return (
    <div className="inline-flex rounded-md border border-white/10 bg-white/[0.04] p-1">
      {markets.map((item) => (
        <button
          key={item.code}
          onClick={() => select(item.code)}
          className={market === item.code ? "rounded bg-emerald-300 px-3 py-2 text-sm font-semibold text-slate-950" : "px-3 py-2 text-sm text-slate-300"}
        >
          {item.label}
        </button>
      ))}
    </div>
  );
}

