## The task

A connected weighted graph. A path from node 1 to node `n` is *restricted* if every step goes to a node that is
**strictly closer** to node `n` (by shortest distance). Count the restricted paths, modulo 10⁹ + 7.

## Background

**Step 1: distances to node `n`.** Run Dijkstra's algorithm starting from node `n`.

**Step 2: count paths.** A restricted path always moves to a closer node, so it can never loop. Count paths with a
DP: `ways[v]` = sum of `ways[u]` over neighbours `u` that are strictly closer to `n`. Process nodes from the
closest to the farthest, so every `ways[u]` is ready when needed. Dijkstra already produces the nodes in that
order.

## Approaches

### 1. Dijkstra from node n gives every node's distance to n; count paths that always move to a node strictly closer to n, processing nodes from closest to farthest

**Complexity.** O(E log n) time, O(n + E) space.

<!-- code: dijkstra_then_count -->

## The general form

*Count paths that always go "downhill" by some measure: compute the measure, then DP in that order.*

- 1786 Number of Restricted Paths From First to Last Node.
- 1976 Number of Ways to Arrive at Destination.
- 329 Longest Increasing Path in a Matrix.

## Edge cases

- Ties in distance (a step must be strictly closer).

## Related problems

- 1976, 329.
