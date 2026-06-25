import { markets } from "@marketpulse/shared";
import type { MarketCode } from "@marketpulse/types";

export function MarketSelect({ value, onChange }: { value: MarketCode; onChange: (market: MarketCode) => void }) {
  return (
    <select className="select" value={value} onChange={(event) => onChange(event.target.value as MarketCode)}>
      {markets.map((market) => (
        <option key={market.code} value={market.code}>
          {market.label}
        </option>
      ))}
    </select>
  );
}

