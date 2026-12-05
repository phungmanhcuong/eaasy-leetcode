## The task

Each edge `[u, v, strength, must]` may be used in a spanning tree; edges with `must = 1` have to be used. You may double the strength of at most `k`
optional edges. The tree's stability is its weakest edge. Return the largest possible stability, or −1 if no spanning tree uses all required edges.

## Background

**Binary search the stability `X`.** A higher target is never easier.

**Checking one `X` (Kruskal-style with union-find):**

1. Add all required edges. Each must already be at least `X` (they cannot be upgraded).
2. Add optional edges that are at least `X` as they are: free.
3. Then optional edges that reach `X` only when doubled: each one that joins two parts costs an upgrade.

Free edges first means upgrades are spent only where needed. `X` works if everything ends up joined with at most `k` upgrades.

Before searching, check that the required edges have no cycle and that the graph can be connected at all; otherwise the answer is −1.

## Approaches

### 1. Binary search the stability X; required edges must all reach X; then join with optional edges already at least X for free, and with optional edges that reach X only when doubled, counting those upgrades; X works if everything is joined with at most k upgrades

**Complexity.** O(E log S · α(n)).

<!-- code: search_with_kruskal -->

## The general form

*"Maximise the weakest edge of a spanning tree" with extras: binary search the answer and check with union-find, cheapest edges first.*

- 3600 Maximize Spanning Tree Stability with Upgrades.
- 1631 Path With Minimum Effort.

## Edge cases

- Required edges that form a cycle (−1).
- A graph that cannot be connected (−1).

## Related problems

- 1631.
