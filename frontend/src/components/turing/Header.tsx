import { useEffect, useState } from "react";
import { Moon, Sun, Cpu } from "lucide-react";
import { Button } from "@/components/ui/button";

const Header = () => {
  const [dark, setDark] = useState(false);

  useEffect(() => {
    const stored = localStorage.getItem("theme");
    const prefersDark =
      stored === "dark" ||
      (!stored && window.matchMedia("(prefers-color-scheme: dark)").matches);
    setDark(prefersDark);
    document.documentElement.classList.toggle("dark", prefersDark);
  }, []);

  const toggle = () => {
    const next = !dark;
    setDark(next);
    document.documentElement.classList.toggle("dark", next);
    localStorage.setItem("theme", next ? "dark" : "light");
  };

  return (
    <header className="glass sticky top-0 z-20 border-b border-border/40 backdrop-blur-xl">
      <div className="container flex items-center justify-between py-4">
        <div className="flex items-center gap-3">
          <div className="flex h-11 w-11 items-center justify-center rounded-xl bg-gradient-primary shadow-glow">
            <Cpu className="h-6 w-6 text-primary-foreground" />
          </div>
          <div>
            <h1 className="text-xl font-extrabold leading-none tracking-tight">
              <span className="gradient-text">Turing</span>
              <span className="text-foreground"> Visualizer</span>
            </h1>
            <p className="text-xs text-muted-foreground">
              Interactive Turing machine simulator
            </p>
          </div>
        </div>

        <Button
          variant="outline"
          size="icon"
          onClick={toggle}
          aria-label="Toggle theme"
          className="h-10 w-10 rounded-xl bg-background/60 backdrop-blur"
        >
          {dark ? <Sun className="h-5 w-5" /> : <Moon className="h-5 w-5" />}
        </Button>
      </div>
    </header>
  );
};

export default Header;
