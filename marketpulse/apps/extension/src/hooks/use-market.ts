import { useEffect, useState } from "react";
import type { MarketCode } from "@marketpulse/types";

export function useMarket() {
  const [market, setMarketState] = useState<MarketCode>("US");

  useEffect(() => {
    chrome.storage.local.get("market", (value) => {
      if (value.market) {
        setMarketState(value.market);
      }
    });
  }, []);

  function setMarket(next: MarketCode) {
    setMarketState(next);
    chrome.storage.local.set({ market: next });
  }

  return { market, setMarket };
}

