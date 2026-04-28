import axios, { AxiosError } from "axios";

// Configurable via VITE_TURING_API in a .env file; defaults to local backend.
export const TURING_API: string =
  (import.meta.env.VITE_TURING_API as string | undefined) ??
  "http://localhost:8080/api/turing-machine/simulate";

export interface SimulationStep {
  step?: number;
  state?: string;
  nextState?: string;
  tape?: string;
  nextTape?: string;
  read?: string;
  write?: string;
  move?: string;
  headPosition?: number;
  description?: string;
  [k: string]: unknown;
}

export interface Transition {
  currentState?: string;
  state?: string;
  read?: string;
  write?: string;
  move?: string;
  nextState?: string;
  [k: string]: unknown;
}

export interface SimulationResponse {
  accepted: boolean;
  finalTape: string;
  steps: SimulationStep[];
  transitions: Transition[];
  states: string[];
}

export interface SimulateRequest {
  language: string;
  input: string;
}

// Backend response format
export interface BackendMachineSimulationResponse {
  machine?: {
    transitions?: Transition[];
    states?: string[];
    [k: string]: unknown;
  };
  steps?: SimulationStep[];
  accepted?: boolean;
  reason?: string;
  finalState?: string;
  finalTape?: string;
  tape?: string | string[] | { [k: string]: unknown };
  languageType?: string;
  [k: string]: unknown;
}

/**
 * Convert superscript characters (ⁿ, ², ᴿ, …) typed via the on-screen
 * Aⁿ keyboard into the ASCII `^x` form that most Turing-machine backends
 * expect (e.g. "aⁿbⁿ" -> "a^n b^n").
 */
const SUPERSCRIPT_MAP: Record<string, string> = {
  "ⁿ": "^n",
  "ᵐ": "^m",
  "ᵏ": "^k",
  "ⁱ": "^i",
  "ᴿ": "^R",
  "⁰": "^0",
  "¹": "^1",
  "²": "^2",
  "³": "^3",
  "⁴": "^4",
  "⁵": "^5",
  "⁶": "^6",
  "⁷": "^7",
  "⁸": "^8",
  "⁹": "^9",
};

export function normalizeLanguage(raw: string): string {
  let out = "";
  for (const ch of raw) out += SUPERSCRIPT_MAP[ch] ?? ch;
  return out.replace(/\s+/g, " ").trim();
}

export class TuringApiError extends Error {
  status?: number;
  isNetwork: boolean;
  constructor(message: string, opts: { status?: number; isNetwork?: boolean } = {}) {
    super(message);
    this.name = "TuringApiError";
    this.status = opts.status;
    this.isNetwork = !!opts.isNetwork;
  }
}

function transformBackendResponse(backendData: BackendMachineSimulationResponse): SimulationResponse {
  // Extract transitions and convert field names
  const transitions: Transition[] = (backendData.machine?.transitions ?? []).map((t: any) => ({
    currentState: t.currentState,
    state: t.currentState,
    read: t.readSymbol,
    write: t.writeSymbol,
    move: t.move,
    nextState: t.nextState,
  }));

  // Extract states (from states array, get the state names)
  const states: string[] = (backendData.machine?.states ?? []).map((s: any) => s.name || s);

  // Convert tape array to string
  let finalTape = "";
  if (typeof backendData.tape === "string") {
    finalTape = backendData.tape;
  } else if (Array.isArray(backendData.tape)) {
    finalTape = backendData.tape.join("");
  } else if (backendData.finalTape) {
    finalTape = backendData.finalTape;
  }

  // Transform steps: backend format to frontend format
  const steps: SimulationStep[] = (backendData.steps ?? []).map((s: any) => ({
    step: s.stepNumber ?? s.step,
    state: s.activeState ?? s.state,
    nextState: s.activeState ?? s.nextState,
    tape: Array.isArray(s.tapeSnapshot) ? s.tapeSnapshot.join("") : s.tape,
    nextTape: Array.isArray(s.tapeSnapshot) ? s.tapeSnapshot.join("") : s.nextTape,
    headPosition: s.headPosition,
    description: s.description,
  }));

  return {
    accepted: backendData.accepted ?? false,
    finalTape,
    steps,
    transitions,
    states,
  };
}

export async function simulateTuring(req: SimulateRequest): Promise<SimulationResponse> {
  const payload: SimulateRequest = {
    language: normalizeLanguage(req.language),
    input: req.input.trim(),
  };

  if (!payload.language) {
    throw new TuringApiError("Please enter a language (e.g. aⁿbⁿ or a^n b^n).");
  }

  try {
    const { data } = await axios.post<BackendMachineSimulationResponse>(TURING_API, payload, {
      headers: { "Content-Type": "application/json", Accept: "application/json" },
      timeout: 20000,
    });
    return transformBackendResponse(data);
  } catch (err) {
    const ax = err as AxiosError<{ message?: string; error?: string }>;

    // No response = network/CORS/server-down
    if (!ax.response) {
      throw new TuringApiError(
        `Cannot reach backend at ${TURING_API}. Make sure your server is running and CORS is enabled for this origin.`,
        { isNetwork: true },
      );
    }

    const status = ax.response.status;
    const body = ax.response.data;
    const serverMsg =
      (body && (body.message || body.error)) ||
      (typeof body === "string" ? body : "") ||
      ax.message;

    throw new TuringApiError(`Backend error (${status}): ${serverMsg}`, { status });
  }
}
