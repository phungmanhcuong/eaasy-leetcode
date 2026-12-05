## The task

Equations `a / b = value` between named variables are given. Answer queries `c / d = ?`; return −1.0 when the
answer cannot be determined (an unknown variable, or no chain of equations connecting the two).

## Background

**Model: a weighted graph.** Variables are nodes. An equation `a / b = v` is an edge `a → b` with weight `v` and
an edge `b → a` with weight `1 / v`. Along a path the weights **multiply**:

```text
a / c = (a / b) · (b / c)
```

So a query is: are `c` and `d` in the same connected component, and if so, what is the product of the weights
on a path from `c` to `d`? (The input is consistent, so every path gives the same product.)

**Per query: a search.** BFS or DFS from `c`, carrying the product so far; O(V + E) per query. With at most 20
equations and 20 queries this is plenty.

**For many queries: weighted union-find.** Union-find (problems 200, 547, 684) answers "same component?" in
near-constant time. Here each node also stores a **weight relative to its parent**, `ratio[x] = x / parent[x]`,
so that after path compression `ratio[x] = x / root`. Then for two nodes with the same root:

```text
c / d = (c / root) / (d / root) = ratio[c] / ratio[d]
```

Two formulas carry the whole structure:

- **find with compression:** `x / root = (x / p) · (p / root)`: multiply the parent's (already compressed)
  ratio into `x`'s;
- **union for `a / b = v`:** attach `root_a` under `root_b` with
  `root_a / root_b = v · (b / root_b) / (a / root_a)`.

A "union-find with weights" is the general tool for **relations that compose along paths**: ratios (multiply),
differences (add: problem 2307-style consistency checks), parity (XOR: bipartiteness, 886 / 785 by union-find).

**Traps.** A query with a variable that never appeared is −1 even for `x / x`. Variables are strings of several
letters, not single characters. Results are floating-point: compare with a tolerance.

## Approaches

### 1. Union-find where every node stores its ratio to the root

**Complexity.** Nearly O(1) amortised per equation and per query.

**Choose it when** there are many queries, or equations arrive over time.

<!-- code: weighted_union_find -->

### 2. Graph with edge weights a/b; each query is a search multiplying along the path

**Complexity.** O(V + E) per query.

**Choose it when** asked this question at its real limits: the most direct solution.

<!-- code: graph_bfs -->

## The general form

*Quantities related along paths of a graph:*

| Problem | Relation along an edge | Tool |
|---|---|---|
| 399 Evaluate Division | ratio (multiply) | search per query, or weighted union-find |
| 2307 Check for Contradictions in Equations | ratio, detect inconsistency | weighted union-find |
| 785 Is Graph Bipartite?, 886 Possible Bipartition | "different side" (parity) | BFS colouring, or union-find with parity |
| 990 Satisfiability of Equality Equations | equal / not equal | plain union-find |
| 1514 Path with Maximum Probability | probabilities (multiply, maximise) | Dijkstra |
| 743 Network Delay Time | distances (add, minimise) | Dijkstra |

## Edge cases

- A variable that appears in no equation (also for `x / x`).
- Two variables in different components.
- A query for a variable against itself (1.0 when it is known).
- Chains that must be composed in both directions.

## Related problems

- 2307 Check for Contradictions in Equations, 990 Satisfiability of Equality Equations, 785 Is Graph Bipartite?,
  547 Number of Provinces.
