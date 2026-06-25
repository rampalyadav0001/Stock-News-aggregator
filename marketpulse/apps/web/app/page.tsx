import Link from "next/link";
import type { ReactNode } from "react";
import { ArrowRight, Gauge, LineChart, ShieldCheck } from "lucide-react";

export default function LandingPage() {
  return (
    <main>
      <section className="bg-ink">
        <div className="mx-auto grid min-h-[calc(100vh-4rem)] max-w-7xl content-center gap-10 px-4 py-16 lg:grid-cols-[1.1fr_0.9fr]">
          <div className="max-w-3xl">
            <h1 className="text-5xl font-bold tracking-normal text-white sm:text-6xl">MarketPulse</h1>
            <p className="mt-5 max-w-2xl text-lg leading-8 text-slate-300">
              Market news ranked by estimated trading impact across US equities, Indian markets, and crypto.
            </p>
            <Link href="/dashboard" className="mt-8 inline-flex items-center gap-2 rounded-md bg-emerald-300 px-5 py-3 font-semibold text-slate-950">
              Open dashboard <ArrowRight className="h-4 w-4" />
            </Link>
          </div>
          <div className="rounded-lg border border-white/10 bg-white/[0.04] p-5">
            <div className="grid gap-4">
              {[
                ["CRITICAL 92", "Fed signals interest rate path shift before market open"],
                ["HIGH 71", "Large-cap tech beats earnings and raises guidance"],
                ["MEDIUM 43", "Crypto exchange expands institutional custody"]
              ].map(([score, title]) => (
                <div key={title} className="rounded-md bg-slate-950/50 p-4">
                  <span className="text-xs font-semibold text-emerald-200">{score}</span>
                  <p className="mt-2 font-medium">{title}</p>
                </div>
              ))}
            </div>
          </div>
        </div>
      </section>
      <section className="border-t border-white/10 bg-panel py-10">
        <div className="mx-auto grid max-w-7xl gap-4 px-4 md:grid-cols-3">
          <Feature icon={<Gauge />} title="Impact ranking" />
          <Feature icon={<LineChart />} title="Trending tickers" />
          <Feature icon={<ShieldCheck />} title="AI-ready architecture" />
        </div>
      </section>
    </main>
  );
}

function Feature({ icon, title }: { icon: ReactNode; title: string }) {
  return (
    <div className="flex items-center gap-3 rounded-lg border border-white/10 bg-white/[0.03] p-4">
      <div className="text-emerald-200">{icon}</div>
      <span className="font-semibold">{title}</span>
    </div>
  );
}
