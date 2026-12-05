## The task

A directed graph without cycles has edge costs. Some nodes are offline (nodes 0 and `n − 1` are always online). A path from 0 to `n − 1` through
online nodes is allowed if its total cost is at most `k`. Its score is its cheapest edge. Return the best score, or −1.

## Background

**Binary search the score `X`.** Keep only edges costing at least `X`. A higher `X` keeps fewer edges, so it only gets harder.

**Checking one `X`.** In a graph without cycles, the cheapest path follows a topological order: relax each node's outgoing edges in that order. The
check passes if the cheapest path to `n − 1` costs at most `k`.

## Approaches

### 1. Binary search the path score X; keep only edges costing at least X between online nodes; in that DAG, the cheapest path from 0 to n - 1 (found in topological order) must cost at most k

**Complexity.** O((n + E) log C).

<!-- code: search_weakest_edge -->

## The general form

*"Maximise the weakest edge, with a budget on the total": binary search the weakest edge, check with a shortest path.*

- 3620 Network Recovery Pathways.
- 1631 Path With Minimum Effort.

## Edge cases

- No allowed path (−1).

## Related problems

- 1631.
