## The task

In a directed graph with no cycles, find a path with exactly `k` edges whose total weight is below `t`. Return the largest such weight, or −1.

## Background

**Which totals are possible?** Weights below `t` are at most 600, so for each node keep a bitset: bit `s` is on if some path of `j` edges ending at
that node weighs exactly `s`.

**One more edge.** For an edge `u → v` of weight `w`, shift `u`'s bitset up by `w` and merge it into `v`'s, dropping totals of `t` or more. After
`k` rounds, the highest bit still on anywhere is the answer.

## Approaches

### 1. For each node keep a bitset of path weights below t that end there after j edges; build step j + 1 from step j by shifting along every edge; the answer is the highest weight reachable with exactly k edges

**Complexity.** O(k · E · t / 64).

<!-- code: sums_by_steps -->

## The general form

*Exact-length paths with a bounded sum: DP over (steps, node) holding a bitset of reachable sums.*

- 3543 Maximum Weighted K-Edge Path.
- 787 Cheapest Flights Within K Stops.

## Edge cases

- `k = 0` (weight 0).
- No path is light enough (−1).

## Related problems

- 787.
