## The task

Each edge `[u, v, cnt]` of an undirected graph is subdivided: `cnt` new nodes are placed on it, turning it into
a chain of `cnt + 1` unit edges. Starting at node 0, return how many nodes (original and new) are reachable
within `maxMoves` moves.

## Background

**Do not build the subdivided graph.** `cnt` can be 10⁴ per edge and there are up to 10⁴ edges: 10⁸ nodes.
The structure allows a two-step computation on the **original** graph.

**Step 1: weighted shortest paths.** Crossing the edge `(u, v)` completely costs `cnt + 1` moves. Run
**Dijkstra** from node 0 with these weights: `dist[x]` = fewest moves to reach original node `x`. Original
nodes with `dist ≤ maxMoves` are reachable.

**Step 2: the new nodes on each edge.** A walker standing on `u` with `maxMoves − dist[u]` moves left can
advance that many new nodes into the edge from `u`'s side; similarly from `v`'s side. The two fronts may
overlap, so

```text
new nodes reached on (u, v) = min( cnt,  left(u) + left(v) )          left(x) = max(0, maxMoves − dist[x])
```

The `min` prevents counting the middle nodes twice when the fronts meet or pass each other.

**Why the best arrival time is what matters.** The number of new nodes reachable from `u`'s side depends only
on the moves remaining at `u`, which is maximised by arriving as early as possible: exactly what Dijkstra
provides. No other route can reach further into the edge from that side.

**Answer** = reachable original nodes + Σ over edges of the formula above.

**Pattern: solve on a compressed graph, then account for what was compressed.** Long chains become weighted
edges; the interior is handled by arithmetic. The same idea appears in 1334 (threshold distances), 2642, and in
grid problems where straight corridors are collapsed.

## Approaches

### 1. Dijkstra on the original nodes; each edge's new nodes are covered from its two ends, capped by the edge's size

**Complexity.** O(E log V) time, O(V + E) space.

<!-- code: dijkstra_then_count_edges -->

## The general form

See the table in [problem 743](../0743-network-delay-time/README.md): shortest paths, then an aggregate.

- 882 Reachable Nodes In Subdivided Graph (count nodes within a budget, including edge interiors).
- 743 Network Delay Time (the largest distance).
- 1334 Find the City With the Smallest Number of Neighbors at a Threshold Distance.
- 2203 Minimum Weighted Subgraph With the Required Paths (three Dijkstra runs combined).
- 1976 Number of Ways to Arrive at Destination.

## Edge cases

- Node 0 has no edges (answer 1).
- Edges with `cnt = 0` (plain edges).
- An edge reached from both ends whose fronts overlap.
- Enough moves to enter an edge but not to reach its far end.
- `maxMoves = 0`.

## Related problems

- 743 Network Delay Time, 1334, 787 Cheapest Flights Within K Stops.
