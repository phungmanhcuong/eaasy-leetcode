## The task

Sort every diagonal of a matrix (the lines going down and to the right) in increasing order, top-left to
bottom-right.

## Background

**Cells on the same diagonal have the same `row − column`.** Moving down-right adds 1 to both, so the
difference stays the same. Use it as a key: collect the values of each diagonal, sort each list, and put the
values back in order going down the diagonal.

**Key for the other diagonals** (down-left) is `row + column`: used in 498, 1424, 51 (N-queens).

**Related:** 498 (diagonal traverse), 1424, 766 (Toeplitz matrix: each diagonal is constant).

## Approaches

### 1. Cells on one diagonal share row - column; collect each diagonal, sort it, and write it back

**Complexity.** O(m · n · log(min(m, n))) time, O(m · n) space.

<!-- code: sort_by_diagonal -->

## The general form

*Diagonals of a grid: key `r − c` (down-right) or `r + c` (down-left).*

- 1329 Sort the Matrix Diagonally.
- 766 Toeplitz Matrix.
- 498 Diagonal Traverse, 1424 Diagonal Traverse II.

## Edge cases

- One row or one column (every diagonal has one cell).
- A single cell.

## Related problems

- 766, 498, 1424.
