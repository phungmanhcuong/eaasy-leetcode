## The task

The cost of a walk is the AND of the weights of the edges it uses (edges may be repeated). For each query `(s, t)`, return the smallest cost
of a walk from `s` to `t`, or −1.

## Background

**More edges can only help.** AND only turns bits off, never on. A walk may repeat edges, so it can visit every edge of its connected group
and come back. So the best cost is the AND of **all** edges in the group.

**Union-find** builds the groups and keeps the AND of each group's edges.

- Same node: 0 (the problem says so).
- Different groups: −1.

## Approaches

### 1. A walk may repeat edges, and AND can only drop bits, so the best walk uses every edge of its connected group; with union-find, keep the AND of all edge weights per group; answer 0 for the same node, -1 for different groups

**Complexity.** O((n + m + q) α(n)).

<!-- code: component_and -->

## The general form

*Walks that may repeat edges and a cost that only improves with more edges: take everything in the connected group.*

- 3108 Minimum Cost Walk in Weighted Graph.
- 1971 Find if Path Exists in Graph.

## Edge cases

- A query between two separate groups (−1).

## Related problems

- 1971.
