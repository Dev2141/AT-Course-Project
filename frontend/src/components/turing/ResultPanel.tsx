import { CheckCircle2, XCircle } from "lucide-react";
import type { SimulationResponse } from "@/lib/turingApi";

interface ResultPanelProps {
  result: SimulationResponse | null;
  highlightIndex?: number | null;
}

const BLANK = "Δ";

const tapeToCells = (tape: string): string[] => {
  if (!tape) return [];
  // Support whitespace-separated or contiguous strings
  const trimmed = tape.trim();
  if (trimmed.includes(" ")) return trimmed.split(/\s+/);
  return Array.from(trimmed).map((c) => (c === "_" ? BLANK : c));
};

const ResultPanel = ({ result, highlightIndex }: ResultPanelProps) => {
  if (!result) {
    return (
      <section className="glass animate-slide-up rounded-2xl p-6 shadow-soft md:p-8">
        <h2 className="mb-2 text-lg font-bold text-foreground">Result</h2>
        <p className="text-sm text-muted-foreground">
          Run a simulation to see the result, final tape and acceptance state.
        </p>
      </section>
    );
  }

  const accepted = result.accepted;
  const cells = tapeToCells(result.finalTape ?? "");

  return (
    <section className="glass animate-scale-in rounded-2xl p-6 shadow-soft md:p-8">
      <div className="flex flex-col gap-6 lg:flex-row lg:items-center lg:justify-between">
        <div className="flex items-center gap-4">
          <div
            className={`flex h-16 w-16 items-center justify-center rounded-2xl shadow-glow ${
              accepted ? "bg-gradient-success" : "bg-gradient-danger"
            }`}
          >
            {accepted ? (
              <CheckCircle2 className="h-8 w-8 text-success-foreground" />
            ) : (
              <XCircle className="h-8 w-8 text-destructive-foreground" />
            )}
          </div>
          <div>
            <p className="text-xs font-semibold uppercase tracking-wider text-muted-foreground">Status</p>
            <p
              className={`text-3xl font-extrabold tracking-tight ${
                accepted ? "text-success" : "text-destructive"
              }`}
            >
              {accepted ? "Accepted" : "Rejected"}
            </p>
          </div>
        </div>

        <div className="flex flex-wrap items-center gap-4 text-sm">
          <Stat label="Steps" value={result.steps?.length ?? 0} />
          <Stat label="States" value={result.states?.length ?? 0} />
          <Stat label="Transitions" value={result.transitions?.length ?? 0} />
        </div>
      </div>

      <div className="mt-6">
        <p className="mb-3 text-xs font-semibold uppercase tracking-wider text-muted-foreground">
          Final Tape
        </p>
        <div className="overflow-x-auto rounded-xl border border-border bg-background/40 p-4">
          <div className="flex min-w-max items-end gap-1">
            {cells.length === 0 ? (
              <span className="font-mono text-muted-foreground">(empty)</span>
            ) : (
              cells.map((c, i) => (
                <div
                  key={i}
                  className={`tape-cell rounded-md ${
                    highlightIndex === i ? "tape-cell-head" : ""
                  }`}
                >
                  {c}
                </div>
              ))
            )}
          </div>
        </div>
      </div>
    </section>
  );
};

const Stat = ({ label, value }: { label: string; value: number }) => (
  <div className="rounded-xl border border-border bg-background/40 px-4 py-2 text-center">
    <p className="text-[10px] font-semibold uppercase tracking-wider text-muted-foreground">
      {label}
    </p>
    <p className="text-xl font-bold text-foreground">{value}</p>
  </div>
);

export default ResultPanel;
