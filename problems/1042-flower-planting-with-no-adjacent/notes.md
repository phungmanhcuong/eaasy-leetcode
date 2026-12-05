## The task

`n` gardens are joined by paths; every garden has **at most 3** paths. Plant one of 4 flower types in each
garden so that gardens joined by a path have different types. Return any valid assignment.

## Background

**Graph colouring is hard in general, trivial with a degree bound.** Deciding whether a graph can be
coloured with `k ≥ 3` colours is NP-complete. But a graph whose maximum degree is `Δ` can always be coloured
with `Δ + 1` colours by the **greedy** algorithm: process the vertices in any order and give each the
smallest colour not used by its already coloured neighbours. A vertex has at most `Δ` neighbours, so at
most `Δ` colours are blocked and one of the `Δ + 1` is free.

Here `Δ ≤ 3` and 4 flower types are available: the greedy never gets stuck, in any order, with no
backtracking.

**Implementation.** Build adjacency lists (the input is 1-indexed); for each garden collect the neighbours'
types (0 = not yet planted, harmless) and pick the first free type.

**Checking.** Many assignments are valid; the tests verify the range of the types and every path.

**Related.** 785 / 886 (2-colouring = bipartiteness, by BFS), 1129, 1857-style DAG colour counts, 210
(ordering instead of colouring); Brooks' theorem says `Δ` colours suffice except for complete graphs and
odd cycles.

## Approaches

### 1. Colour the gardens one by one with any flower type not used by an already coloured neighbour

**Complexity.** O(n + e) time and space.

<!-- code: greedy_colouring -->

## The general form

*Colouring with more colours than the maximum degree: greedy always succeeds.*

- 1042 Flower Planting With No Adjacent (degree ≤ 3, four colours).
- 785 Is Graph Bipartite?, 886 Possible Bipartition (two colours: BFS / union-find).
- 1857 Largest Color Value in a Directed Graph.
- 2077-style neighbourhood constraints.

## Edge cases

- No paths (any types).
- A complete graph on four gardens (all four types needed).
- Paths listed in either direction.
- Odd cycles (need three types).

## Related problems

- 785 Is Graph Bipartite?, 886 Possible Bipartition, 207.
