## The task

A square matrix is an *X-matrix* if every cell on its two diagonals is non-zero and every other cell is zero. Check it.

## Background

**A cell is on a diagonal** when `r = c` (main) or `r + c = n − 1` (the other one). Check each cell against the rule.

## Approaches

### 1. A cell is on a diagonal when r == c or r + c == n - 1; those must be non-zero and all other cells zero

**Complexity.** O(n²).

<!-- code: diagonals_vs_rest -->

## The general form

*Diagonals of a square grid: `r = c` and `r + c = n − 1`.*

- 2319 Check if Matrix Is X-Matrix.
- 1572 Matrix Diagonal Sum.

## Edge cases

- The centre cell of an odd-sized matrix is on both diagonals.

## Related problems

- 1572.
