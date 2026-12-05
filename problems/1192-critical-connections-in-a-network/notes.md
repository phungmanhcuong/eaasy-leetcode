## The task

A connected undirected network of `n` servers is given by its connections. A connection is *critical* if
removing it disconnects some servers. Return all critical connections (the **bridges** of the graph), in
any order.

## Background

**Bridges and cycles.** An edge is a bridge iff it lies on **no cycle**. Testing each edge by removing it
and re-checking connectivity costs O(e · (n + e)): far too slow for 10⁵ edges.

**Tarjan's low-link algorithm: one DFS.** Run a depth-first search and record for every vertex

```text
disc[u] = the time u was discovered
low[u]  = the smallest discovery time reachable from u's DFS subtree using at most one non-tree (back) edge
```

Computation:

```text
low[u] = disc[u]
for each neighbour v (except through the edge we arrived by):
    v unvisited:  DFS into v;  low[u] = min(low[u], low[v])
                  if low[v] > disc[u]:  (u, v) is a bridge
    v visited:    low[u] = min(low[u], disc[v])            back edge
```

**Why `low[v] > disc[u]` means bridge.** The subtree of `v` has no back edge reaching `u` or any ancestor
of `u`: the tree edge `(u, v)` is its only connection to the rest. If `low[v] ≤ disc[u]`, some back edge
closes a cycle through `(u, v)`.

**Skip the parent edge, not the parent vertex.** Tracking the **edge id** used to enter a vertex (rather
than the parent's identity) stays correct with parallel edges.

**Iterative DFS.** With up to 10⁵ vertices a recursive DFS can overflow the call stack (certainly in
Python). The explicit-stack version keeps, per vertex, a cursor into its adjacency list; when a vertex is
finished, its `low` value is propagated to the vertex below it on the stack and the bridge test is made
there.

**Checking.** The edges may be returned in any order and either orientation: the tests compare sets of
unordered pairs.

**The same DFS quantities** give articulation points (`low[v] ≥ disc[u]`), 2-edge-connected components and,
in directed graphs, strongly connected components.

## Approaches

### 1. DFS with discovery times and low-links (explicit stack): a tree edge (p, u) is a bridge iff low[u] > disc[p]

**Complexity.** O(n + e) time and space.

<!-- code: low_link_iterative -->

## The general form

*Connectivity structure from one DFS (discovery time + low-link):*

| Question | Condition at tree edge (u, v) |
|---|---|
| bridge (1192) | `low[v] > disc[u]` |
| articulation point (1568-style) | `low[v] ≥ disc[u]` (root: at least two children) |
| strongly connected components | `low[u] == disc[u]` closes a component |

- 1192 Critical Connections in a Network.
- 1568 Minimum Number of Days to Disconnect Island (articulation points on a grid).
- 2360 / 2127 (cycles in functional graphs), 207 (cycle detection).
- 684 Redundant Connection (an edge on a cycle: union-find).

## Edge cases

- A tree (every edge is a bridge).
- A single cycle (no bridge).
- Cycles sharing only a vertex (no bridge, though the vertex is an articulation point).
- Two vertices and one edge.

## Related problems

- 684 Redundant Connection, 1568, 323.
