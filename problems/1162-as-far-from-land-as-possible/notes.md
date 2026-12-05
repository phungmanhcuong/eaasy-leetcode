## The task

In an `n × n` grid of water (0) and land (1), find a water cell whose Manhattan distance to the **nearest**
land cell is as large as possible, and return that distance; −1 if the grid has no land or no water.

## Background

**"Distance to the nearest of many sources" = multi-source BFS.** Enqueue **all** land cells at distance 0
and expand in rounds. A water cell is first reached by the wave from its nearest land cell, so its BFS
level is exactly its distance to the nearest land. The answer is the level of the **last** cell reached.

Manhattan distance equals the 4-directional shortest-path length in a grid without obstacles, which is why
BFS computes it.

**Why not one BFS per water cell.** That is O(n⁴); the multi-source search visits each cell once: O(n²).

**DP alternative (two sweeps).** `dist[r][c] = min(dist of up, left) + 1` in a forward pass, then
`min(dist of down, right) + 1` in a backward pass: the classic distance transform, also O(n²), no queue.

**Same pattern** (see [problem 934](../0934-shortest-bridge/README.md)): 542 (01 matrix: distance for every
cell), 994 (rotting oranges: last level = time), 286 (walls and gates), 1765 (map of highest peak), 2812.

## Approaches

### 1. BFS from all land cells at once; the last water cell reached is the farthest from land

**Complexity.** O(n²) time and space.

<!-- code: multi_source_bfs -->

## The general form

See [problem 934](../0934-shortest-bridge/README.md): distances from a set of sources.

- 1162 As Far from Land as Possible (the maximum of the nearest-source distances).
- 542 01 Matrix (all of them).
- 994 Rotting Oranges, 286 Walls and Gates.
- 2812 Find the Safest Path in a Grid (distance field, then a search on it).

## Edge cases

- No land or no water (−1).
- A single land cell in a corner (distance `2(n − 1)`).
- Land everywhere except one cell (1).

## Related problems

- 542 01 Matrix, 994 Rotting Oranges, 934.
