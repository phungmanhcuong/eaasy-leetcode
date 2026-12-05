## The task

Build an `m × n` grid of free (`.`) and blocked (`#`) cells with exactly `k` paths (right/down moves) from the top-left to the bottom-right cell, or
return an empty list if that is impossible. `k ≤ 4`.

## Background

**k choices of where to drop.** Keep the whole top row free, the last `k` cells of the second row free, and the right column free; block the rest.
A path goes right along the top, drops to the second row at one of those `k` columns, then goes right and down the right side. That is exactly `k`
paths, and it fits whenever `k ≤ n` (and `m ≥ 2`). If the grid is too narrow, do the same with the first two columns when `k ≤ m`.

**What is left.** With `m, n ≤ 3` and `k = 4`, only the 3 × 3 grid has enough room; a fixed pattern with 4 paths works there. A single row or column
always has exactly one path. In every other case even the empty grid has fewer than `k` paths, so the answer is empty.

The tests count the paths of the returned grid, since many grids are correct.

## Approaches

### 1. Keep the top row free and let the path drop to the second row at any of k columns, then follow the second row and the right column; if the grid is too narrow, do the same down the first two columns; a 3 x 3 grid with k = 4 uses a fixed pattern, and anything else is impossible

**Complexity.** O(m · n).

<!-- code: staircase_choices -->

## The general form

*"Build a grid with exactly k paths": make the number of choices visible, one decision point with k options.*

- 3988 Create Grid With Exactly K Paths I.
- 3963 Create Grid With Exactly One Path.

## Edge cases

- One row or column (only `k = 1`).
- 2 × 2 with `k ≥ 3`, 2 × 3 with `k = 4` (impossible).

## Related problems

- 3963.
