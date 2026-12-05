## The task

For a pair of nodes `(a, b)`, let `incident(a, b)` be the number of edges touching `a` or `b`. For each query,
count the pairs with `incident > query`. (There can be several edges between the same two nodes.)

## Background

**Almost just degrees.** `incident(a, b) = deg(a) + deg(b) − (edges between a and b)`. If we ignore the last
part, the count is "pairs whose degrees add up to more than the query".

**Counting pairs by sum: sort and use two pointers.** With sorted degrees, if `deg[lo] + deg[hi] > query`, then
`deg[hi]` works with every degree from `lo` to `hi − 1`: count them all at once and move `hi` down. Otherwise
move `lo` up.

**Then fix the pairs that share edges.** Only pairs joined by an edge have the extra part, and there are at most
`E` such pairs. If the degree sum passed the query but the real count does not, remove that pair from the count.

**Related:** 1615 (maximal network rank), 259 and 2824 (counting pairs by sum with two pointers).

## Approaches

### 1. Count pairs with deg(a) + deg(b) > q using sorted degrees and two pointers; then fix pairs joined by several edges, whose real count is deg(a) + deg(b) - shared

**Complexity.** O(n log n + q · (n + E)).

<!-- code: degrees_then_fix -->

## The general form

*Count pairs by a sum that has a small correction for some pairs: count without it, then fix those pairs.*

- 1782 Count Pairs Of Nodes.
- 1615 Maximal Network Rank.
- 2824 Count Pairs Whose Sum is Less than Target.

## Edge cases

- Several edges between the same two nodes.
- No edges.

## Related problems

- 1615, 2824.
