import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from "@/components/ui/select";
import { Delete, Keyboard, Loader2, Play, RotateCcw, Sparkles } from "lucide-react";
import { useState } from "react";

const KEY_ROWS = [
  ["q", "w", "e", "r", "t", "y", "u", "i", "o", "p"],
  ["a", "s", "d", "f", "g", "h", "j", "k", "l"],
  ["z", "x", "c", "v", "b", "n", "m"],
];
const KEYS_DIGITS = ["0", "1", "2", "3", "4", "5", "6", "7", "8", "9"];
const SUPERSCRIPTS: Record<string, string> = {
  n: "ⁿ",
  m: "ᵐ",
  k: "ᵏ",
  i: "ⁱ",
  R: "ᴿ",
  "2": "²",
  "3": "³",
};

interface InputPanelProps {
  language: string;
  input: string;
  mode: string;
  loading: boolean;
  onLanguageChange: (v: string) => void;
  onInputChange: (v: string) => void;
  onModeChange: (v: string) => void;
  onSimulate: () => void;
  onReset: () => void;
}

const InputPanel = ({
  language,
  input,
  mode,
  loading,
  onLanguageChange,
  onInputChange,
  onModeChange,
  onSimulate,
  onReset,
}: InputPanelProps) => {
  const [showKeyboard, setShowKeyboard] = useState(false);

  const append = (s: string) => onLanguageChange(language + s);
  const backspace = () => onLanguageChange(language.slice(0, -1));

  return (
    <section className="glass animate-slide-up rounded-2xl p-6 shadow-soft md:p-8">
      <div className="mb-6 flex items-center gap-3">
        <div className="flex h-10 w-10 items-center justify-center rounded-xl bg-gradient-primary shadow-glow">
          <Sparkles className="h-5 w-5 text-primary-foreground" />
        </div>
        <div>
          <h2 className="text-lg font-bold text-foreground">Configuration</h2>
          <p className="text-sm text-muted-foreground">Define your machine and input</p>
        </div>
      </div>

      <div className="grid gap-5 md:grid-cols-3">
        <div className="space-y-2 md:col-span-1">
          <Label htmlFor="language" className="text-xs font-semibold uppercase tracking-wider text-muted-foreground">
            Language
          </Label>
          <Input
            id="language"
            value={language}
            onChange={(e) => onLanguageChange(e.target.value)}
            onFocus={() => setShowKeyboard(true)}
            onBlur={(e) => {
              const next = e.relatedTarget as HTMLElement | null;
              if (!next || !next.closest("[data-an-keyboard]")) {
                setShowKeyboard(false);
              }
            }}
            placeholder="e.g., aⁿbⁿ, palindrome"
            className="h-11 bg-background/60 font-mono"
          />
        </div>

        <div className="space-y-2">
          <Label htmlFor="input" className="text-xs font-semibold uppercase tracking-wider text-muted-foreground">
            Input String
          </Label>
          <Input
            id="input"
            value={input}
            onChange={(e) => onInputChange(e.target.value)}
            placeholder="Enter input string"
            className="h-11 bg-background/60 font-mono"
          />
        </div>

        <div className="space-y-2">
          <Label className="text-xs font-semibold uppercase tracking-wider text-muted-foreground">Mode</Label>
          <Select value={mode} onValueChange={onModeChange}>
            <SelectTrigger className="h-11 bg-background/60">
              <SelectValue />
            </SelectTrigger>
            <SelectContent>
              <SelectItem value="auto">Auto Detect</SelectItem>
              <SelectItem value="pattern">Pattern Mode</SelectItem>
              <SelectItem value="custom">Custom Mode</SelectItem>
            </SelectContent>
          </Select>
        </div>
      </div>

      {showKeyboard && (
        <div
          data-an-keyboard
          tabIndex={-1}
          onMouseDown={(e) => e.preventDefault()}
          className="mt-5 animate-slide-up space-y-3 rounded-xl border border-primary/30 bg-background/80 p-4 shadow-glow backdrop-blur"
        >
          <div className="flex items-center gap-2">
            <Keyboard className="h-4 w-4 text-primary" />
            <span className="text-xs font-semibold uppercase tracking-wider text-muted-foreground">
              Aⁿ Keyboard — type letters then raise to a power
            </span>
          </div>

          <div className="flex flex-wrap justify-center gap-1.5">
            {KEYS_DIGITS.map((ch) => (
              <button
                key={`d-${ch}`}
                type="button"
                onClick={() => append(ch)}
                className="h-9 w-9 rounded-md border border-border bg-background font-mono text-sm font-semibold text-foreground transition-all hover:scale-110 hover:border-primary/60 hover:bg-secondary"
              >
                {ch}
              </button>
            ))}
          </div>

          {KEY_ROWS.map((row, i) => (
            <div key={`row-${i}`} className="flex flex-wrap justify-center gap-1.5" style={{ paddingLeft: i * 12 }}>
              {row.map((ch) => (
                <button
                  key={`k-${ch}`}
                  type="button"
                  onClick={() => append(ch)}
                  className="h-10 w-10 rounded-md border border-border bg-background font-mono text-base font-semibold text-foreground transition-all hover:scale-110 hover:border-primary/60 hover:bg-secondary hover:shadow-glow"
                >
                  {ch}
                </button>
              ))}
            </div>
          ))}

          <div className="flex flex-wrap justify-center gap-1.5">
            <button
              type="button"
              onClick={() => append(" ")}
              className="h-10 w-full max-w-[260px] rounded-md border border-border bg-background font-mono text-sm font-semibold text-foreground transition-all hover:border-primary/60 hover:bg-secondary"
            >
              Space
            </button>
            <button
              type="button"
              onClick={backspace}
              className="flex h-10 items-center gap-1.5 rounded-md border border-destructive/40 bg-destructive/5 px-4 font-mono text-sm font-semibold text-destructive transition-all hover:bg-destructive hover:text-destructive-foreground"
            >
              <Delete className="h-4 w-4" />
              Backspace
            </button>
          </div>

          <div className="flex flex-wrap items-center justify-center gap-2 border-t border-border pt-3">
            <span className="text-xs font-semibold uppercase tracking-wider text-muted-foreground">
              Raise to:
            </span>
            {Object.entries(SUPERSCRIPTS).map(([key, sup]) => (
              <button
                key={`s-${key}`}
                type="button"
                onClick={() => append(sup)}
                title={`Raise to ${key}`}
                className="h-10 min-w-[2.75rem] rounded-lg border border-primary/40 bg-primary/10 px-2 font-mono text-base font-bold text-primary transition-all hover:scale-110 hover:bg-gradient-primary hover:text-primary-foreground hover:shadow-glow"
              >
                <span className="opacity-60">x</span>
                {sup}
              </button>
            ))}
          </div>
        </div>
      )}

      <div className="mt-6 flex flex-wrap gap-3">
        <Button
          onClick={onSimulate}
          disabled={loading}
          size="lg"
          className="h-12 min-w-[180px] gap-2 bg-gradient-primary text-primary-foreground shadow-elegant transition-all hover:scale-[1.02] hover:shadow-glow"
        >
          {loading ? (
            <>
              <Loader2 className="h-4 w-4 animate-spin" />
              Simulating…
            </>
          ) : (
            <>
              <Play className="h-4 w-4 fill-current" />
              Simulate
            </>
          )}
        </Button>
        <Button
          onClick={onReset}
          variant="outline"
          size="lg"
          className="h-12 gap-2 border-border bg-background/60 backdrop-blur transition-all hover:bg-secondary"
        >
          <RotateCcw className="h-4 w-4" />
          Reset
        </Button>
      </div>
    </section>
  );
};

export default InputPanel;
