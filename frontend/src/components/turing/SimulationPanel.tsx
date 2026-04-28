import { useEffect, useRef, useState } from "react";
import { Button } from "@/components/ui/button";
import { ChevronRight, Pause, Play, Rewind, Footprints } from "lucide-react";
import type { SimulationStep } from "@/lib/turingApi";

interface SimulationPanelProps {
  steps: SimulationStep[];
  currentStep: number;
  onStepChange: (i: number) => void;
}

const formatStep = (s: SimulationStep, idx: number) => {
  const from = s.state ?? "—";
  const to = s.nextState ?? from;
  const tapeBefore = s.tape ?? "";
  const tapeAfter = s.nextTape ?? tapeBefore;
  const read = s.read ?? "·";
  const write = s.write ?? "·";
  const move = s.move ?? "·";
  return {
    n: s.step ?? idx + 1,
    from,
    to,
    tapeBefore,
    tapeAfter,
    read,
    write,
    move,
    description: s.description,
  };
};

const SimulationPanel = ({ steps, currentStep, onStepChange }: SimulationPanelProps) => {
  const [playing, setPlaying] = useState(false);
  const timerRef = useRef<number | null>(null);
  const listRef = useRef<HTMLDivElement | null>(null);

  useEffect(() => {
    if (!playing) return;
    timerRef.current = window.setInterval(() => {
      onStepChange(Math.min(currentStep + 1, steps.length - 1));
    }, 700);
    return () => {
      if (timerRef.current) window.clearInterval(timerRef.current);
    };
  }, [playing, currentStep, steps.length, onStepChange]);

  useEffect(() => {
    if (currentStep >= steps.length - 1) setPlaying(false);
  }, [currentStep, steps.length]);

  useEffect(() => {
    const node = listRef.current?.querySelector<HTMLDivElement>(`[data-step-idx="${currentStep}"]`);
    node?.scrollIntoView({ behavior: "smooth", block: "nearest" });
  }, [currentStep]);

  const next = () => onStepChange(Math.min(currentStep + 1, Math.max(steps.length - 1, 0)));
  const reset = () => {
    setPlaying(false);
    onStepChange(0);
  };

  return (
    <section className="glass animate-slide-up rounded-2xl p-6 shadow-soft md:p-8">
      <div className="mb-5 flex flex-wrap items-center justify-between gap-3">
        <div className="flex items-center gap-3">
          <div className="flex h-10 w-10 items-center justify-center rounded-xl bg-gradient-accent">
            <Footprints className="h-5 w-5 text-accent-foreground" />
          </div>
          <div>
            <h2 className="text-lg font-bold text-foreground">Step-by-Step Simulation</h2>
            <p className="text-sm text-muted-foreground">
              {steps.length === 0
                ? "No steps yet"
                : `Step ${Math.min(currentStep + 1, steps.length)} of ${steps.length}`}
            </p>
          </div>
        </div>

        <div className="flex flex-wrap gap-2">
          <Button
            size="sm"
            variant="outline"
            onClick={reset}
            disabled={steps.length === 0}
            className="gap-2 bg-background/60"
          >
            <Rewind className="h-4 w-4" />
            Restart
          </Button>
          <Button
            size="sm"
            variant="outline"
            onClick={next}
            disabled={steps.length === 0 || currentStep >= steps.length - 1}
            className="gap-2 bg-background/60"
          >
            <ChevronRight className="h-4 w-4" />
            Next Step
          </Button>
          <Button
            size="sm"
            onClick={() => setPlaying((p) => !p)}
            disabled={steps.length === 0}
            className="gap-2 bg-gradient-primary text-primary-foreground hover:opacity-90"
          >
            {playing ? <Pause className="h-4 w-4" /> : <Play className="h-4 w-4 fill-current" />}
            {playing ? "Pause" : "Play"}
          </Button>
        </div>
      </div>

      {/* Progress bar */}
      <div className="mb-4 h-2 w-full overflow-hidden rounded-full bg-secondary">
        <div
          className="h-full bg-gradient-primary transition-all duration-500"
          style={{
            width: steps.length === 0 ? "0%" : `${((currentStep + 1) / steps.length) * 100}%`,
          }}
        />
      </div>

      <div
        ref={listRef}
        className="max-h-[360px] space-y-2 overflow-y-auto rounded-xl border border-border bg-background/40 p-3"
      >
        {steps.length === 0 ? (
          <p className="py-8 text-center text-sm text-muted-foreground">
            Run a simulation to see step-by-step execution.
          </p>
        ) : (
          steps.map((s, i) => {
            const f = formatStep(s, i);
            const active = i === currentStep;
            return (
              <div
                key={i}
                data-step-idx={i}
                onClick={() => onStepChange(i)}
                className={`cursor-pointer rounded-lg border p-3 font-mono text-sm transition-all ${
                  active
                    ? "border-primary bg-primary/10 shadow-soft"
                    : "border-border/60 bg-card/40 hover:border-primary/40 hover:bg-secondary/60"
                }`}
              >
                <div className="mb-1 flex items-center justify-between">
                  <span
                    className={`text-xs font-bold uppercase tracking-wider ${
                      active ? "text-primary" : "text-muted-foreground"
                    }`}
                  >
                    Step {f.n}
                  </span>
                  <span className="text-xs text-muted-foreground">
                    ({f.read}, {f.write}, {f.move})
                  </span>
                </div>
                <div className="text-foreground">
                  <span className="text-muted-foreground">State:</span>{" "}
                  <span className="font-semibold">{f.from}</span>
                  <span className="mx-1 text-primary">→</span>
                  <span className="font-semibold">{f.to}</span>
                </div>
                {(f.tapeBefore || f.tapeAfter) && (
                  <div className="mt-1 truncate text-xs text-muted-foreground">
                    Tape:{" "}
                    <span className="text-foreground">{f.tapeBefore || "—"}</span>
                    <span className="mx-1 text-primary">→</span>
                    <span className="text-foreground">{f.tapeAfter || "—"}</span>
                  </div>
                )}
                {f.description ? (
                  <div className="mt-1 text-xs italic text-muted-foreground">{f.description}</div>
                ) : null}
              </div>
            );
          })
        )}
      </div>
    </section>
  );
};

export default SimulationPanel;
