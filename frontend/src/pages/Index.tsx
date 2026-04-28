import { useMemo, useState } from "react";
import { toast } from "sonner";
import Header from "@/components/turing/Header";
import InputPanel from "@/components/turing/InputPanel";
import ResultPanel from "@/components/turing/ResultPanel";
import TransitionTable from "@/components/turing/TransitionTable";
import GraphVisualizer from "@/components/turing/GraphVisualizer";
import SimulationPanel from "@/components/turing/SimulationPanel";
import {
  simulateTuring,
  TuringApiError,
  type SimulationResponse,
} from "@/lib/turingApi";
import { AlertCircle } from "lucide-react";

const Index = () => {
  const [language, setLanguage] = useState("aⁿbⁿ");
  const [input, setInput] = useState("aabb");
  const [mode, setMode] = useState("auto");
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState<SimulationResponse | null>(null);
  const [error, setError] = useState<string | null>(null);
  const [currentStep, setCurrentStep] = useState(0);

  const onSimulate = async () => {
    if (!language.trim() || !input.trim()) {
      toast.error("Please provide both a language and an input string.");
      return;
    }
    setLoading(true);
    setError(null);
    setCurrentStep(0);
    try {
      const data = await simulateTuring({ language, input });
      setResult(data);
      toast.success(data.accepted ? "Input accepted ✓" : "Input rejected ✗");
    } catch (e) {
      const msg =
        e instanceof TuringApiError
          ? e.message
          : e instanceof Error
            ? e.message
            : "Unexpected error while simulating.";
      setError(msg);
      toast.error(msg);
    } finally {
      setLoading(false);
    }
  };

  const onReset = () => {
    setResult(null);
    setError(null);
    setCurrentStep(0);
    setInput("");
    setLanguage("");
  };

  const activeStep = result?.steps?.[currentStep];
  const activeState = (activeStep?.nextState ?? activeStep?.state) as string | undefined;

  // Find which transition matches current step
  const activeTransitionIndex = useMemo(() => {
    if (!result || !activeStep) return null;
    const idx = result.transitions.findIndex(
      (t) =>
        String(t.currentState ?? t.state) === String(activeStep.state) &&
        String(t.read ?? "") === String(activeStep.read ?? "") &&
        String(t.nextState) === String(activeStep.nextState),
    );
    return idx >= 0 ? idx : null;
  }, [result, activeStep]);

  const headIndex = (activeStep?.headPosition as number | undefined) ?? null;

  return (
    <div className="min-h-screen">
      <Header />

      <main className="container space-y-6 py-8">
        {/* Hero */}
        <div className="animate-fade-in mb-2 text-center">
          <h2 className="text-3xl font-extrabold tracking-tight md:text-4xl">
            <span className="gradient-text">Visualize</span> any Turing Machine
          </h2>
          <p className="mx-auto mt-2 max-w-2xl text-sm text-muted-foreground md:text-base">
            Watch transitions execute step-by-step on an animated tape, with a live state
            diagram and exportable transition table.
          </p>
        </div>

        <InputPanel
          language={language}
          input={input}
          mode={mode}
          loading={loading}
          onLanguageChange={setLanguage}
          onInputChange={setInput}
          onModeChange={setMode}
          onSimulate={onSimulate}
          onReset={onReset}
        />

        {error && (
          <div className="animate-scale-in flex items-start gap-3 rounded-2xl border border-destructive/30 bg-destructive/10 p-4 text-sm text-destructive">
            <AlertCircle className="mt-0.5 h-5 w-5 shrink-0" />
            <p>{error}</p>
          </div>
        )}

        <ResultPanel result={result} highlightIndex={headIndex} />

        <div className="grid gap-6 lg:grid-cols-2">
          <SimulationPanel
            steps={result?.steps ?? []}
            currentStep={currentStep}
            onStepChange={setCurrentStep}
          />
          <TransitionTable
            transitions={result?.transitions ?? []}
            activeIndex={activeTransitionIndex}
          />
        </div>

        <GraphVisualizer
          states={result?.states ?? []}
          transitions={result?.transitions ?? []}
          activeState={activeState ?? null}
        />

        <footer className="pb-4 pt-8 text-center text-xs text-muted-foreground">
          Built with React, React Flow & Tailwind • Connect to{" "}
          <code className="rounded bg-secondary px-1.5 py-0.5 font-mono">
            POST /api/turing/simulate
          </code>
        </footer>
      </main>
    </div>
  );
};

export default Index;
