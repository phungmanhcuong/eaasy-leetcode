## The task

An undirected graph has a value on each node and a travel time on each edge. A walk starts and ends at node 0 and
takes at most `maxTime`. Nodes may be visited many times, but each node's value counts only once. Return the highest
total value (the *quality*) of such a walk.

## Background

**The limits make brute force possible.** Every edge takes at least 10 time units and `maxTime ≤ 100`, so a walk has at
most 10 edges. Each node has at most 4 edges. So there are at most about 4¹⁰ walks to try.

**DFS over walks.** Keep a visit count per node: a node's value is added only on its first visit, and the count goes
back down when the DFS returns. Every time the walk is at node 0, it may end there, so record its quality.

## Approaches

### 1. Each edge takes at least 10 time units and maxTime is at most 100, so a walk has at most 10 edges; try every walk from node 0 with DFS, count each node's value once, and record the quality whenever the walk is back at node 0

**Complexity.** O(4¹⁰) walks at most.

<!-- code: dfs_all_walks -->

## The general form

*Small depth and few edges per node: try every walk with backtracking.*

- 2065 Maximum Path Quality of a Graph.
- 1219 Path with Maximum Gold.

## Edge cases

- No time to leave node 0 (just its own value).

## Related problems

- 1219.
