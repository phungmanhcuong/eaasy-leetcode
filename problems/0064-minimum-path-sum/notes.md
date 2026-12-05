## The task

Each cell of an m × n grid holds a non-negative cost. Moving only right or down from the top-left to the
bottom-right cell, find the smallest possible sum of the cells on the path.

## Background

**From counting to optimising.** Problem 62 counted paths with `ways = above + left`. Replace "sum of the counts"
by "the better of the two, plus my own cost" and the same table computes a cheapest path:

```text
cost[r][c] = grid[r][c] + min(cost[r-1][c], cost[r][c-1])
```

**Why this is correct (optimal substructure).** The cheapest path to a cell ends with a step from above or from
the left, and the part before that step must itself be a cheapest path to that neighbour; otherwise swapping in
a cheaper one would improve the whole. This "an optimal solution is built from optimal solutions of
sub-problems" property is what dynamic programming requires.

**Why greedy fails.** "Always step to the cheaper neighbour" looks only one cell ahead. In the grid
`[[1,2,100],[3,100,100],[1,1,1]]` it goes right to the 2 and is then forced through a 100; the best path goes down
first. The DP considers every path implicitly, at O(1) per cell.

**The graph view.** The grid is a directed acyclic graph with edges right and down. Shortest paths in a DAG are
computed by relaxing the nodes in topological order, and row-by-row order is one. With moves in all four
directions the graph has cycles, no fixed order works, and Dijkstra's algorithm is needed (1631, 778).

## Approaches

### 1. Cheapest cost to each cell, one row kept

One array holds the current row. Initialising it to `[0, ∞, ∞, …]` lets the first row be processed by the general
rule: its cells can only be reached from the left because "above" is ∞.

**Complexity.** Time O(m·n), space O(n).

**Choose it when** asked this question and the input should stay intact.

<!-- code: dp_row -->

### 2. Overwrite the grid with the costs

Store each cell's best cost in the cell itself.

**Complexity.** Time O(m·n), extra space O(1).

**Choose it when** modifying the input is acceptable. Say so explicitly in an interview: destroying the caller's
data is a decision, not a detail.

<!-- code: dp_in_place -->

## The general form

See the table in [problem 62](../0062-unique-paths/README.md). To report the **path** and not only its cost,
keep the full table (or a "came from" marker per cell) and walk back from the goal, always to the neighbour that
gave the minimum.

## Edge cases

- A single row or column: the only path is the whole row or column.
- A single cell.
- Grids where the locally cheapest step is wrong.

## Related problems

- 62 Unique Paths, 63 Unique Paths II, 120 Triangle, 174 Dungeon Game, 1631 Path With Minimum Effort.
