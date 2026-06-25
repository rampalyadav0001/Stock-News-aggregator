"use client";

import type { MarketCode } from "@marketpulse/types";
import { create } from "zustand";

interface MarketState {
  market: MarketCode;
  setMarket: (market: MarketCode) => void;
}

export const useMarketStore = create<MarketState>((set) => ({
  market: "US",
  setMarket: (market) => set({ market })
}));

