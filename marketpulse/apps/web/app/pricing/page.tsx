export default function PricingPage() {
  return (
    <main className="mx-auto max-w-5xl px-4 py-8">
      <h1 className="text-2xl font-bold">Pricing</h1>
      <div className="mt-6 grid gap-4 md:grid-cols-3">
        {["Free", "Pro", "Desk"].map((plan) => (
          <div key={plan} className="rounded-lg border border-white/10 bg-white/[0.04] p-5">
            <h2 className="text-lg font-semibold">{plan}</h2>
            <p className="mt-2 text-sm text-slate-400">Impact-ranked news, trending tickers, and watchlists.</p>
          </div>
        ))}
      </div>
    </main>
  );
}

