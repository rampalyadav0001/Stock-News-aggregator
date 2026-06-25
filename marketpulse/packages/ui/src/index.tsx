import { clsx } from "clsx";
import type { ButtonHTMLAttributes, PropsWithChildren } from "react";

export function Button({ className, ...props }: ButtonHTMLAttributes<HTMLButtonElement>) {
  return (
    <button
      className={clsx(
        "inline-flex h-10 items-center justify-center rounded-md bg-emerald-400 px-4 text-sm font-semibold text-slate-950 transition hover:bg-emerald-300 disabled:opacity-50",
        className
      )}
      {...props}
    />
  );
}

export function Surface({ children, className }: PropsWithChildren<{ className?: string }>) {
  return <div className={clsx("rounded-lg border border-white/10 bg-white/[0.04]", className)}>{children}</div>;
}

