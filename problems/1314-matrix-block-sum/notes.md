## The task

For every cell, return the sum of all cells within `k` rows and `k` columns of it (the square "block" around
it, cut off at the edges of the grid).

## Background

**2D prefix sums.** `pre[r][c]` holds the sum of everything above and to the left. Any rectangle's sum is
then four lookups:

```text
sum = pre[r2][c2] − pre[r1][c2] − pre[r2][c1] + pre[r1][c1]
```

The last term is added back because it was subtracted twice.

**Clamp the corners.** Near the edges the block would stick out of the grid; clamp its corners to the grid
first.

Building the table is O(m · n), and every block is O(1): O(m · n) total instead of O(m · n · k²).

**Related:** 304 (range sum 2D), 1292 (largest square under a threshold), 1277.

## Approaches

### 1. Build 2D prefix sums once; each block sum is one rectangle query with its corners clamped to the grid

**Complexity.** O(m · n) time and space.

<!-- code: prefix_sums -->

## The general form

*Sums over rectangles: 2D prefix sums.*

- 1314 Matrix Block Sum.
- 304 Range Sum Query 2D - Immutable.
- 1292 Maximum Side Length of a Square with Sum ≤ Threshold.

## Edge cases

- `k = 0` (the matrix itself).
- `k` larger than the grid (every block is the whole grid).
- One row or column.

## Related problems

- 304, 1292.
