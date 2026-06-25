import type { Metadata } from "next";
import Link from "next/link";
import { Activity } from "lucide-react";
import "./globals.css";
import { Providers } from "./providers";

export const metadata: Metadata = {
  title: "MarketPulse",
  description: "AI-ready market news ranked by impact."
};

export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return (
    <html lang="en" className="dark">
      <body>
        <Providers>
          <header className="border-b border-white/10 bg-ink/95">
            <div className="mx-auto flex h-16 max-w-7xl items-center justify-between px-4">
              <Link href="/" className="flex items-center gap-2 text-lg font-semibold">
                <Activity className="h-5 w-5 text-emerald-300" />
                MarketPulse
              </Link>
              <nav className="flex items-center gap-4 text-sm text-slate-300">
                <Link href="/dashboard">Dashboard</Link>
                <Link href="/watchlist">Watchlist</Link>
                <Link href="/pricing">Pricing</Link>
                <Link href="/login">Login</Link>
              </nav>
            </div>
          </header>
          {children}
        </Providers>
      </body>
    </html>
  );
}

