## The task

A triangle of numbers has 1 value in its first row, 2 in the second, and so on. Starting at the top, each step
moves to one of the two adjacent numbers in the row below (index `c` or `c + 1`). Return the smallest possible
sum of a top-to-bottom path. The follow-up asks for O(n) extra memory for `n` rows.

## Background

This is problem 64 (minimum path sum) on a triangular grid: the same optimal-substructure argument, the same
failure of greedy (the smaller neighbour now may lead into expensive territory), the same O(1) work per cell.

**Which direction to fill?** Two symmetric definitions work:

- **top-down:** `cost[r][c]` = cheapest path from the top to `(r, c)`: a cell is reached from `(r−1, c−1)` or
  `(r−1, c)`; the edges of each row have only one predecessor, and the answer is the minimum over the last row.
- **bottom-up:** `best[r][c]` = cheapest path from `(r, c)` to the base: a cell continues to `(r+1, c)` or
  `(r+1, c+1)`. Every cell has **two** successors, so there are no edge cases, and the answer is the single value
  at the top.

The bottom-up direction is cleaner here, and that is a general hint: **when a structure fans out from one start
to many ends, compute from the ends towards the start** (and the reverse for a funnel). Fewer boundary cases
appear on the side where the structure is "wide".

**One array.** Going up row by row, `best[c] = value + min(best[c], best[c + 1])`. Sweeping `c` from left to
right is safe because `best[c + 1]` is read before it is overwritten (see the direction table in problem 119).
One extra cell of 0 "below the base" removes the special case for the last row.

## Approaches

### 1. From the last row upwards, one array

**Complexity.** One step per cell: O(n²) time, O(n) space.

**Choose it when** asked this question; it answers the follow-up.

<!-- code: bottom_up -->

### 2. Recursion from the top with memo

"The cheapest path from here is my value plus the cheaper of my two children's answers." Without the memo each
cell's answer is recomputed along every path that reaches it: exponential.

**Complexity.** O(n²) states, each O(1): O(n²) time and memory.

**Choose it when** deriving the recurrence; it is the same computation in the other evaluation order.

<!-- code: top_down_memo -->

## The general form

See the grid-path table in problem 62. Other "falling path" members:

- 931 Minimum Falling Path Sum: three predecessors per cell in a square grid.
- 1289 Minimum Falling Path Sum II: any column except the same one: keep the two smallest values of the previous
  row.
- 1937 Maximum Number of Points with Cost: a transition over the whole previous row, done with left and right
  sweeps.
- 174 Dungeon Game: must be filled from the end, because the requirement is about the minimum along the path.

## Edge cases

- A single row.
- Negative values.
- A best path that runs along an edge.
- A locally cheaper step that leads to a worse total.

## Related problems

- 64 Minimum Path Sum, 931 Minimum Falling Path Sum, 118 Pascal's Triangle, 174 Dungeon Game.
