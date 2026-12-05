## The task

You start on cell `(0, 0)` of an `m × n` grid, having paid its entry cost `1`. Seconds alternate: on a move second you step right or down and pay the
new cell's entry cost `(i + 1) · (j + 1)`; on a wait second you stay and pay `waitCost[i][j]`. The first second is a move. Return the least total
cost to reach `(m − 1, n − 1)`.

## Background

**What a path costs.** Because moves and waits take turns, you wait exactly once on every cell between the start and the end. So a path costs the
entry costs of all its cells plus the wait costs of the cells in the middle.

**Right/down path DP.** Each cell's best cost comes from the cell above or to the left.

## Approaches

### 1. Moves and waits take turns, so the cost of a path is the entry cost (i + 1) * (j + 1) of every cell on it plus the wait cost of every cell except the first and last; a right/down path DP finds the cheapest

**Complexity.** O(m · n).

<!-- code: path_with_waits -->

## The general form

*Grid paths with a fixed pattern of actions: work out what each cell adds, then a plain path DP.*

- 3603 Minimum Cost Path with Alternating Directions II.
- 64 Minimum Path Sum.

## Edge cases

- A single cell (cost 1).

## Related problems

- 64.
