## The task

For a threshold `T`, an edge is *light* if its weight is at most `T`, otherwise *heavy*. Return the smallest `T` for which some path from `source` to
`target` uses at most `k` heavy edges, or −1.

## Background

**Monotone.** Raising `T` only turns heavy edges light, so once a threshold works, every higher one does too. The answer is 0 or one of the edge
weights, so binary-search over those values.

**Testing one threshold.** Give light edges cost 0 and heavy edges cost 1. The fewest heavy edges on a path is a shortest path with 0/1 costs, which a
0-1 BFS (a deque: cost-0 moves go to the front) finds in O(n + m).

If even "everything light" leaves `target` unreachable, the answer is −1.

## Approaches

### 1. A higher threshold only turns heavy edges light, so if a threshold works every higher one works; binary-search over 0 and the edge weights, and test a threshold with 0-1 BFS (light edge costs 0, heavy edge costs 1) to see whether at most k heavy edges are needed

**Complexity.** O((n + m) log m).

<!-- code: search_threshold -->

## The general form

*"Smallest threshold such that a path exists": binary search on the threshold, then a reachability or shortest-path check.*

- 3924 Minimum Threshold Path With Limited Heavy Edges.
- 1631 Path With Minimum Effort.

## Edge cases

- `source = target` (0).
- No path at all (−1).

## Related problems

- 1631, 2290.
