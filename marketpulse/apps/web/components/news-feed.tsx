"use client";

import { fetchNews, trackEvent } from "@marketpulse/shared";
import { useQuery } from "@tanstack/react-query";
import { ExternalLink } from "lucide-react";
import { useMarketStore } from "@/lib/store";
import { ImpactBadge } from "./impact-badge";

export function NewsFeed() {
  const market = useMarketStore((state) => state.market);
  const { data, isLoading, isError } = useQuery({ queryKey: ["news", market], queryFn: () => fetchNews(market) });

  if (isLoading) {
    return <div className="py-8 text-sm text-slate-400">Loading impact-ranked news...</div>;
  }

  if (isError) {
    return <div className="py-8 text-sm text-rose-200">News feed is unavailable.</div>;
  }

  return (
    <div className="divide-y divide-white/10">
      {(data?.content ?? []).map((item) => (
        <article key={item.id} className="grid gap-3 py-5">
          <div className="flex flex-wrap items-center gap-3">
            <ImpactBadge level={item.impactLevel} score={item.impactScore} />
            <span className="text-xs text-slate-400">{item.source ?? "MarketPulse"}</span>
            <span className="text-xs text-slate-500">{new Date(item.publishedAt).toLocaleString()}</span>
          </div>
          <h2 className="text-lg font-semibold leading-snug">{item.title}</h2>
          {item.summary ? <p className="max-w-3xl text-sm leading-6 text-slate-300">{item.summary}</p> : null}
          <a
            className="inline-flex w-fit items-center gap-2 text-sm font-medium text-emerald-200"
            href={item.url}
            target="_blank"
            rel="noreferrer"
            onClick={() => trackEvent({ eventType: "NEWS_CLICKED", marketCode: item.market, newsId: item.id })}
          >
            Open article <ExternalLink className="h-4 w-4" />
          </a>
        </article>
      ))}
    </div>
  );
}

