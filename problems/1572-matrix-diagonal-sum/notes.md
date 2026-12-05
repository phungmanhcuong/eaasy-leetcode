## The task

Return the sum of the numbers on both diagonals of a square matrix, counting the centre cell only once.

## Background

**Row `i` has one cell on each diagonal:** `mat[i][i]` and `mat[i][n − 1 − i]`. When `n` is odd, the middle
row's two cells are the same cell, so subtract it once.

## Approaches

### 1. Add mat[i][i] and mat[i][n-1-i] for every row; for odd n the centre was added twice, so subtract it once

**Complexity.** O(n).

<!-- code: two_diagonals -->

## The general form

*Diagonals of a square: index `(i, i)` and `(i, n − 1 − i)`.*

- 1572 Matrix Diagonal Sum.
- 766 Toeplitz Matrix.

## Edge cases

- A 1 × 1 matrix.
- Even `n` (no shared centre).

## Related problems

- 766.
