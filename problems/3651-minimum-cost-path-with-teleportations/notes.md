## The task

Start at the top-left cell of a grid. A move right or down costs the value of the cell you enter. A teleport, usable at most `k` times, takes you for
free from a cell to any cell whose value is at most the current cell's value. Return the least cost to reach the bottom-right cell.

## Background

**Layers by teleports used.** `best_t` is the least cost to stand on each cell using at most `t` teleports.

- Teleport step: a cell can be reached for free from any cell with an equal or larger value. Sort the cells by value from large to small; a running
  minimum of `best_{t−1}` gives every cell its teleport cost (cells with equal values share it).
- Walking step: then allow right/down moves on top, like a normal grid path DP.

Each of the `k` layers costs one sort-order pass plus one grid pass.

## Approaches

### 1. best_t[cell] = least cost to reach a cell using at most t teleports; a teleport layer gives each cell the best cost of any cell with an equal or larger value (a suffix minimum over cells sorted by value); then a right/down pass adds normal moves

**Complexity.** O(k · m · n) after one sort.

<!-- code: teleport_layers -->

## The general form

*A limited number of special moves: one DP layer per use; a "go to any cell with value ≤ mine" move becomes a running minimum over sorted values.*

- 3651 Minimum Cost Path with Teleportations.
- 64 Minimum Path Sum.

## Edge cases

- `k = 0` (a plain path DP).

## Related problems

- 64.
