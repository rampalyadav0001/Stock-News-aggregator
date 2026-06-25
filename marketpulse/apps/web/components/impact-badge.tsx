import type { ImpactLevel } from "@marketpulse/types";
import { clsx } from "clsx";

const styles: Record<ImpactLevel, string> = {
  LOW: "bg-slate-500/20 text-slate-200",
  MEDIUM: "bg-sky-400/20 text-sky-200",
  HIGH: "bg-amber-400/20 text-amber-100",
  CRITICAL: "bg-rose-400/20 text-rose-100"
};

export function ImpactBadge({ level, score }: { level: ImpactLevel; score: number }) {
  return <span className={clsx("rounded px-2 py-1 text-xs font-semibold", styles[level])}>{level} {score}</span>;
}

