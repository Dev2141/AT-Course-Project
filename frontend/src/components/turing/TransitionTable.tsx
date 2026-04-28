import { Button } from "@/components/ui/button";
import { Download, Table2 } from "lucide-react";
import type { Transition } from "@/lib/turingApi";

interface TransitionTableProps {
  transitions: Transition[];
  activeIndex?: number | null;
}

const norm = (t: Transition) => ({
  current: String(t.currentState ?? t.state ?? "—"),
  read: String(t.read ?? "—"),
  write: String(t.write ?? "—"),
  move: String(t.move ?? "—"),
  next: String(t.nextState ?? "—"),
});

const exportCsv = (transitions: Transition[]) => {
  const rows = [["Current State", "Read", "Write", "Move", "Next State"]];
  transitions.forEach((t) => {
    const n = norm(t);
    rows.push([n.current, n.read, n.write, n.move, n.next]);
  });
  const csv = rows.map((r) => r.map((c) => `"${c.replace(/"/g, '""')}"`).join(",")).join("\n");
  const blob = new Blob([csv], { type: "text/csv;charset=utf-8;" });
  const url = URL.createObjectURL(blob);
  const a = document.createElement("a");
  a.href = url;
  a.download = "transitions.csv";
  a.click();
  URL.revokeObjectURL(url);
};

const moveBadge = (m: string) => {
  const up = m.toUpperCase();
  if (up === "L") return "bg-accent/15 text-accent";
  if (up === "R") return "bg-primary/15 text-primary";
  return "bg-muted text-muted-foreground";
};

const TransitionTable = ({ transitions, activeIndex }: TransitionTableProps) => {
  return (
    <section className="glass animate-slide-up rounded-2xl p-6 shadow-soft md:p-8">
      <div className="mb-5 flex flex-wrap items-center justify-between gap-3">
        <div className="flex items-center gap-3">
          <div className="flex h-10 w-10 items-center justify-center rounded-xl bg-gradient-accent">
            <Table2 className="h-5 w-5 text-accent-foreground" />
          </div>
          <div>
            <h2 className="text-lg font-bold text-foreground">Transition Table</h2>
            <p className="text-sm text-muted-foreground">
              {transitions.length} transition{transitions.length === 1 ? "" : "s"}
            </p>
          </div>
        </div>
        <Button
          variant="outline"
          size="sm"
          onClick={() => exportCsv(transitions)}
          disabled={transitions.length === 0}
          className="gap-2 bg-background/60"
        >
          <Download className="h-4 w-4" />
          Export CSV
        </Button>
      </div>

      <div className="max-h-[420px] overflow-auto rounded-xl border border-border">
        <table className="w-full border-collapse text-sm">
          <thead className="sticky top-0 z-10 bg-secondary/80 backdrop-blur">
            <tr className="text-left">
              {["Current State", "Read", "Write", "Move", "Next State"].map((h) => (
                <th
                  key={h}
                  className="border-b border-border px-4 py-3 text-xs font-semibold uppercase tracking-wider text-muted-foreground"
                >
                  {h}
                </th>
              ))}
            </tr>
          </thead>
          <tbody>
            {transitions.length === 0 ? (
              <tr>
                <td colSpan={5} className="px-4 py-8 text-center text-muted-foreground">
                  No transitions yet — run a simulation.
                </td>
              </tr>
            ) : (
              transitions.map((t, i) => {
                const n = norm(t);
                const isActive = activeIndex === i;
                return (
                  <tr
                    key={i}
                    className={`border-b border-border/60 font-mono transition-colors ${
                      isActive
                        ? "bg-primary/10"
                        : i % 2 === 0
                          ? "bg-background/30"
                          : "bg-background/10"
                    } hover:bg-secondary/60`}
                  >
                    <td className="px-4 py-3 font-semibold text-foreground">{n.current}</td>
                    <td className="px-4 py-3 text-foreground">{n.read}</td>
                    <td className="px-4 py-3 text-foreground">{n.write}</td>
                    <td className="px-4 py-3">
                      <span className={`inline-flex h-7 w-7 items-center justify-center rounded-md text-xs font-bold ${moveBadge(n.move)}`}>
                        {n.move}
                      </span>
                    </td>
                    <td className="px-4 py-3 font-semibold text-foreground">{n.next}</td>
                  </tr>
                );
              })
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
};

export default TransitionTable;
