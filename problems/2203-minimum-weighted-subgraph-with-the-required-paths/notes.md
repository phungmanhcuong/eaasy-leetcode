## The task

A directed graph has weighted edges. Choose a set of edges (a subgraph) in which both `src1` and `src2` can reach
`dest`. Return the smallest total weight of such a set, or −1.

## Background

**The two paths join and then share the road.** In the best subgraph, the path from `src1` and the path from `src2` meet
at some node `v`, and from there use one common path to `dest`. Shared edges are paid only once.

**Three shortest-path runs.** Dijkstra from `src1`, from `src2`, and from `dest` on the **reversed** graph (which gives
every node's distance *to* `dest`). Then try every meeting node `v`: `d1[v] + d2[v] + d3[v]`. The meeting node can also be
`src1`, `src2` or `dest` itself.

## Approaches

### 1. The two paths join at some node v and share the rest to dest; run Dijkstra from src1, from src2, and from dest on the reversed graph; the answer is the smallest d1[v] + d2[v] + d3[v]

**Complexity.** O((n + E) log n).

<!-- code: three_dijkstras -->

## The general form

*Paths that must meet: shortest distances from each start (and to the goal), then try every meeting point.*

- 2203 Minimum Weighted Subgraph With the Required Paths.
- 743 Network Delay Time.

## Edge cases

- `dest` cannot be reached (−1).
- Totals above 32 bits.

## Related problems

- 743.
