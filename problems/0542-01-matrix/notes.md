## The task

Given a matrix of 0s and 1s (with at least one 0), return a matrix holding, for every cell, the distance to the
**nearest 0**, where a step moves to a horizontally or vertically adjacent cell.

## Background

**Running a search from every 1** to find its nearest 0 costs O(m·n) per cell: O((m·n)²) in total.

**Reverse the direction: search from the zeros, all at once.** Put **every 0 into the queue at distance 0** and
run one breadth-first search. BFS explores in order of distance, so the first time a cell is reached, it is
reached from the nearest source: its distance is final. Each cell is visited once: O(m·n).

*Multi-source BFS* can be pictured as adding a virtual super-source connected to all zeros; it is the standard
answer to "distance to the nearest of many targets" (994 Rotting Oranges, 1162 As Far from Land as Possible,
286 Walls and Gates, 417's reachability).

**Mark cells when they are enqueued.** Setting the distance at the moment a cell is added to the queue (here:
`dist ≠ −1`) prevents the same cell from being added by several neighbours.

**The DP alternative: two sweeps.** The shortest path to a zero uses some combination of the four directions.
Any shortest path on a grid can be arranged to come either "from the upper-left side" or "from the lower-right
side" in a way that two directional passes capture:

1. top-left to bottom-right: `dist = 1 + min(up, left)`;
2. bottom-right to top-left: `dist = min(dist, 1 + min(down, right))`.

After both, every cell holds its true distance. No queue, O(1) extra memory. The initial "infinite" value must
be larger than any distance but small enough that adding 1 does not overflow (`m + n` works).

The two-sweep trick is the grid version of problem 821 (Shortest Distance to a Character): a left-to-right pass
and a right-to-left pass.

## Approaches

### 1. Breadth-first search started from all zeros at once

**Complexity.** O(m·n) time and space.

**Choose it when** asked this question; it generalises to obstacles and other move sets.

<!-- code: multi_source_bfs -->

### 2. Two sweeps: from the top-left, then from the bottom-right

**Complexity.** O(m·n) time, O(1) extra space besides the result.

**Choose it when** memory matters and the grid has no obstacles.

<!-- code: two_pass_dp -->

## The general form

See the "start from the targets" table in [problem 417](../0417-pacific-atlantic-water-flow/README.md).
Distance to the nearest of several sources:

| Problem | Sources | Notes |
|---|---|---|
| 542 01 Matrix | all zeros | BFS or two sweeps |
| 994 Rotting Oranges | all rotten oranges | the last distance reached is the answer |
| 1162 As Far from Land as Possible | all land cells | the maximum distance |
| 286 Walls and Gates | all gates | walls block the search |
| 821 Shortest Distance to a Character | all positions of the character | 1-D: two passes |
| 1765 Map of Highest Peak | all water cells | the same BFS |

## Edge cases

- A matrix of zeros only.
- A single zero in a corner.
- One row or one column.
- A cell whose nearest zero lies below or to the right (the first sweep alone is wrong for it).

## Related problems

- 994 Rotting Oranges, 1162 As Far from Land as Possible, 286 Walls and Gates, 821.
