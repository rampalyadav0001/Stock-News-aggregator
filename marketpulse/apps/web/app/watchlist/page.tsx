export default function WatchlistPage() {
  return (
    <main className="mx-auto max-w-5xl px-4 py-8">
      <h1 className="text-2xl font-bold">Watchlist</h1>
      <div className="mt-6 rounded-lg border border-white/10 bg-white/[0.04] p-5">
        <form className="flex flex-wrap gap-3">
          <input className="h-10 min-w-56 rounded-md border border-white/10 bg-slate-950 px-3 text-sm" placeholder="Ticker, e.g. AAPL" />
          <button className="h-10 rounded-md bg-emerald-300 px-4 text-sm font-semibold text-slate-950">Add</button>
        </form>
      </div>
    </main>
  );
}

