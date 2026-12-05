## The task

`grid[r][c]` is the elevation of a cell (the values are a permutation of `0 … n² − 1`). At time `t` the water
level is `t`, and you can swim between adjacent cells whose elevations are both at most `t`, instantly. Return
the least time at which the bottom-right corner can be reached from the top-left corner.

## Background

**A minimax path.** At time `t`, a path is usable iff **every** cell on it has elevation ≤ `t`. So the answer
is

```text
min over all paths of ( max elevation on the path )
```

a *bottleneck shortest path*: the cost of a path is its worst cell, not the sum.

**Approach 1: Dijkstra with `max` in place of `+`.** Grow the set of reachable cells, always entering the
**lowest** cell on the frontier (a min-heap keyed by elevation). The answer is the highest cell entered up to
the moment the target is popped. Dijkstra's argument carries over because extending a path never lowers its
cost (`max` is monotone, like adding non-negative weights). This is also Prim's algorithm for the minimum
spanning tree, stopped when the target joins.

**Approach 2: binary search on the answer.** "Can the target be reached at time `t`?" is **monotone** in `t`
(more water never hurts) and easy to test: a DFS/BFS over cells with elevation ≤ `t`. Binary search `t` in
`[max(start, end), n² − 1]`: about `log(n²)` flood fills.

**Approach 3: union-find over time.** Process the cells in increasing elevation; when a cell goes under water,
union it with its already-flooded neighbours; stop when the two corners are connected (Kruskal's view of the
same spanning tree). The elevations being a permutation makes "the cell with elevation t" a direct lookup.

All three run in O(n² log n). They are the three standard tools for bottleneck problems; which one is most
convenient depends on whether the bottleneck is on cells or edges and whether the queries are many (union-find
handles offline batches of queries: problem 1697, 2503).

## Approaches

### 1. Dijkstra where the cost of a path is its highest cell: always expand the lowest reachable cell

**Complexity.** O(n² log n) time, O(n²) space.

**Choose it when** asked this question.

<!-- code: dijkstra_minimax -->

### 2. Binary search on the time t; test whether the corner is reachable through cells of height <= t

**Complexity.** O(n² log n) time, O(n²) space.

**Choose it when** the monotone predicate is the first thing you see.

<!-- code: binary_search_time -->

## The general form

*Minimise the worst step of a path (bottleneck path):*

| Problem | Bottleneck | Tools |
|---|---|---|
| 778 Swim in Rising Water | highest cell | Dijkstra-max, binary search + BFS, union-find |
| 1631 Path With Minimum Effort | largest height difference between neighbours | the same three |
| 1102 Path With Maximum Minimum Value | lowest cell (maximise) | max-heap version |
| 1970 Last Day Where You Can Still Cross | day of flooding | binary search or reverse union-find |
| 2812 Find the Safest Path in a Grid | distance to the nearest thief | BFS for distances, then any of the above |

## Edge cases

- A 1 × 1 grid.
- The start or the end is the highest cell on every path.
- A long low detour that beats the short direct route.

## Related problems

- 1631 Path With Minimum Effort, 1102, 1970 Last Day Where You Can Still Cross, 743.
