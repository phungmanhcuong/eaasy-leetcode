## The task

Walk from the top-left to the bottom-right cell of a grid, moving up / down / left / right. Cells with 1 are
obstacles, but you may remove at most `k` of them along the way. Return the fewest steps, or −1.

## Background

**The budget is part of the state.** Whether you can continue depends on where you are **and** how many
removals you have left. So BFS runs over states `(row, column, removals left)`. Every step costs 1, so BFS
finds the shortest path.

**Prune with "the most budget left".** Reaching a cell again later (with more steps) is only useful if you
arrive with **more** removals left than any earlier visit. So store, for each cell, the best budget seen,
and skip arrivals that are not better. This keeps the work around O(m · n · k) and usually much less.

**A shortcut.** The shortest possible path has `m + n − 2` steps. If `k` is at least that, you can simply
walk straight and break through everything.

**The pattern "BFS over (position, resource left)"** appears in 787 (flights with at most k stops), 864
(keys collected), 1129 (last edge colour), 2290.

## Approaches

### 1. BFS over (cell, eliminations left); keep for each cell the most eliminations left on arrival, and skip worse arrivals

**Complexity.** O(m · n · k) time in the worst case, O(m · n) space.

<!-- code: bfs_with_eliminations_left -->

## The general form

See [problem 1129](../1129-shortest-path-with-alternating-colors/README.md): BFS on an expanded state.

- 1293 Shortest Path in a Grid with Obstacles Elimination.
- 787 Cheapest Flights Within K Stops.
- 864 Shortest Path to Get All Keys.
- 2290 Minimum Obstacle Removal to Reach Corner.

## Edge cases

- A 1 × 1 grid (0 steps).
- No obstacles.
- A wall with no budget (−1).
- A detour that avoids using the budget.

## Related problems

- 787, 864, 2290.
