export default function LoginPage() {
  return <AuthForm title="Login" action="Sign in" />;
}

function AuthForm({ title, action }: { title: string; action: string }) {
  return (
    <main className="mx-auto max-w-md px-4 py-12">
      <h1 className="text-2xl font-bold">{title}</h1>
      <form className="mt-6 grid gap-3 rounded-lg border border-white/10 bg-white/[0.04] p-5">
        <input className="h-10 rounded-md border border-white/10 bg-slate-950 px-3 text-sm" placeholder="Email" />
        <input className="h-10 rounded-md border border-white/10 bg-slate-950 px-3 text-sm" placeholder="Password" type="password" />
        <button className="h-10 rounded-md bg-emerald-300 px-4 text-sm font-semibold text-slate-950">{action}</button>
      </form>
    </main>
  );
}

