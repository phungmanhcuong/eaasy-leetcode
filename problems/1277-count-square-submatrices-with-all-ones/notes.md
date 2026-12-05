## The task

Count all square submatrices (of any size) that contain only 1s.

## Background

**Largest square ending at each cell.** Let `size[r][c]` be the side of the largest all-1 square whose
bottom-right corner is `(r, c)`. For a cell containing 1:

```text
size[r][c] = 1 + min(size[r−1][c], size[r][c−1], size[r−1][c−1])
```

The square can only grow as far as its three neighbours (above, left, and diagonal) allow. This is the DP
of problem 221 (maximal square).

**Counting falls out for free.** If the largest square ending at `(r, c)` has side `k`, then squares of side
1, 2, …, `k` all end there: exactly `k` squares. Every square has exactly one bottom-right corner, so
adding up all `size[r][c]` counts each square once.

**Related:** 221 (largest square), 1139 (largest square with a 1-border), 1504 (count all-1
**rectangles**), 85.

## Approaches

### 1. size[r][c] = 1 + min(up, left, up-left) for a 1-cell; it is also the number of squares with (r, c) as bottom-right corner

**Complexity.** O(m · n) time and space (one row is enough with a little care).

<!-- code: dp_largest_square -->

## The general form

*Squares of ones: the largest square ending at each corner.*

- 1277 Count Square Submatrices with All Ones.
- 221 Maximal Square.
- 1139 Largest 1-Bordered Square.
- 1504 Count Submatrices With All Ones.

## Edge cases

- All zeros.
- A single row (only 1 × 1 squares).
- A zero in the middle that breaks the big squares.

## Related problems

- 221 Maximal Square, 1139, 1504.
