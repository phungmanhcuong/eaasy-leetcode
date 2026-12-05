## The task

A directed graph has a colour (a letter) on each node. A path's value is the count of its most frequent colour.
Return the largest path value, or −1 if the graph has a cycle.

## Background

**Process nodes in topological order** (Kahn's algorithm: repeatedly take nodes with no remaining incoming edges).
If some nodes are never taken, there is a cycle.

**DP with 26 counts per node.** `best[v][c]` = the most nodes of colour `c` on any path ending at `v`. Passing along
an edge `v → u` lets `u` inherit `v`'s counts; then `u` adds itself when it is processed.

## Approaches

### 1. Process nodes in topological order (Kahn's algorithm); for each node keep, per colour, the most nodes of that colour on any path ending there; a cycle means not all nodes get processed

**Complexity.** O(26 · (n + E)).

<!-- code: kahn_counts -->

## The general form

*Best paths in a directed graph without cycles: DP in topological order (and the order also finds cycles).*

- 1857 Largest Color Value in a Directed Graph.
- 207 Course Schedule.
- 329 Longest Increasing Path in a Matrix.

## Edge cases

- A self-loop (a cycle: −1).
- No edges (1).

## Related problems

- 207, 329.
