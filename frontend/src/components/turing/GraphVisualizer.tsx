import { useMemo } from "react";
import ReactFlow, {
  Background,
  BackgroundVariant,
  Controls,
  MarkerType,
  Handle,
  Position,
  type Edge,
  type Node,
} from "reactflow";
import "reactflow/dist/style.css";
import { Network } from "lucide-react";
import type { Transition } from "@/lib/turingApi";
import dagre from "dagre";

interface GraphVisualizerProps {
  states: string[];
  transitions: Transition[];
  activeState?: string | null;
}

const isFinalState = (s: string) => /^q[hH]$|halt|accept|final/i.test(s);
const isStartState = (s: string, idx: number) => idx === 0 || /^q?0$|start/i.test(s);

const StateNode = ({ data }: { data: { label: string; final: boolean; active: boolean; start: boolean } }) => {
  return (
    <div className="relative">
      <Handle type="target" position={Position.Left} className="!bg-transparent !border-transparent !h-1 !w-1" />
      {data.start && (
        <div className="absolute right-full mr-2 top-1/2 -translate-y-1/2 text-xs font-bold uppercase text-accent whitespace-nowrap">
          start →
        </div>
      )}
      <div
        className={`flex h-20 w-20 items-center justify-center rounded-full font-mono text-base font-bold transition-all ${
          data.active
            ? "bg-gradient-primary text-primary-foreground shadow-glow animate-pulse-glow"
            : "bg-card text-foreground shadow-soft"
        } border-2 border-primary`}
      >
        {data.final && (
          <div className="absolute inset-1 rounded-full border-2 border-primary" />
        )}
        <span className="relative z-10">{data.label}</span>
      </div>
      <Handle type="source" position={Position.Right} className="!bg-transparent !border-transparent !h-1 !w-1" />
    </div>
  );
};

const nodeTypes = { state: StateNode };

const GraphVisualizer = ({ states, transitions, activeState }: GraphVisualizerProps) => {
  const { nodes, edges } = useMemo(() => {
    const list = states && states.length > 0
      ? states
      : Array.from(new Set(transitions.flatMap((t) => [
          String(t.currentState ?? t.state ?? ""),
          String(t.nextState ?? ""),
        ]).filter(Boolean)));

    // Group transitions by (from -> to) and combine labels
    const grouped = new Map<string, string[]>();
    transitions.forEach((t) => {
      const from = String(t.currentState ?? t.state ?? "");
      const to = String(t.nextState ?? "");
      if (!from || !to) return;
      const label = `(${t.read ?? "·"}, ${t.write ?? "·"}, ${t.move ?? "·"})`;
      const key = `${from}__${to}`;
      const arr = grouped.get(key) ?? [];
      arr.push(label);
      grouped.set(key, arr);
    });

    const edges: Edge[] = Array.from(grouped.entries()).map(([key, labels]) => {
      const [source, target] = key.split("__");
      return {
        id: key,
        source,
        target,
        label: labels.join("\n"),
        type: "default",
        animated: true,
        labelBgPadding: [6, 4],
        labelBgBorderRadius: 6,
        markerEnd: { type: MarkerType.ArrowClosed, color: "hsl(var(--primary))" },
        style: { strokeWidth: 2 },
      };
    });

    const dagreGraph = new dagre.graphlib.Graph();
    dagreGraph.setDefaultEdgeLabel(() => ({}));
    dagreGraph.setGraph({ rankdir: "LR", nodesep: 60, ranksep: 100 });

    list.forEach((s) => {
      dagreGraph.setNode(s, { width: 100, height: 100 });
    });

    edges.forEach((edge) => {
      dagreGraph.setEdge(edge.source, edge.target);
    });

    dagre.layout(dagreGraph);

    const nodes: Node[] = list.map((s, i) => {
      const nodeWithPosition = dagreGraph.node(s);
      return {
        id: s,
        type: "state",
        position: {
          x: nodeWithPosition.x - 40,
          y: nodeWithPosition.y - 40,
        },
        data: {
          label: s,
          final: isFinalState(s),
          start: isStartState(s, i),
          active: activeState === s,
        },
      };
    });

    return { nodes, edges };
  }, [states, transitions, activeState]);

  return (
    <section className="glass animate-slide-up rounded-2xl p-6 shadow-soft md:p-8">
      <div className="mb-5 flex items-center gap-3">
        <div className="flex h-10 w-10 items-center justify-center rounded-xl bg-gradient-primary shadow-glow">
          <Network className="h-5 w-5 text-primary-foreground" />
        </div>
        <div>
          <h2 className="text-lg font-bold text-foreground">State Diagram</h2>
          <p className="text-sm text-muted-foreground">
            Drag, zoom and pan to explore the machine
          </p>
        </div>
      </div>

      <div className="h-[480px] overflow-hidden rounded-xl border border-border bg-background/40">
        {nodes.length === 0 ? (
          <div className="flex h-full items-center justify-center text-muted-foreground">
            No states to display — run a simulation.
          </div>
        ) : (
          <ReactFlow
            nodes={nodes}
            edges={edges}
            nodeTypes={nodeTypes}
            fitView
            fitViewOptions={{ padding: 0.3 }}
            proOptions={{ hideAttribution: true }}
          >
            <Background variant={BackgroundVariant.Dots} gap={20} size={1} color="hsl(var(--border))" />
            <Controls />
          </ReactFlow>
        )}
      </div>
    </section>
  );
};

export default GraphVisualizer;
