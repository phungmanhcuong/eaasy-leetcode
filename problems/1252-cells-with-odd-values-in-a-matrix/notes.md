## The task

Start with an `m × n` zero matrix. For each `[r, c]` in `indices`, increment every cell of row `r` and every
cell of column `c`. Return the number of cells with an odd value.

## Background

**A cell's value splits into a row part and a column part.** Cell `(i, j)` ends with
`rowCount[i] + colCount[j]`. Only parities matter, and a sum is odd iff **exactly one** summand is odd.

**Count without touching the cells.** With `R` rows of odd count and `C` columns of odd count:

```text
odd cells = R · (n − C) + (m − R) · C
```

O(m + n + number of operations) instead of updating `m` or `n` cells per operation.

**Separable updates** (a row effect plus a column effect) recur in 2482 (difference between ones and zeros
in rows and columns), 2718 (sum of matrix after queries: process in reverse), 1572, 2661.

## Approaches

### 1. Only the parity of increments per row and per column matters; a cell is odd iff exactly one of its row and column was incremented an odd number of times

**Complexity.** O(m + n + operations) time, O(m + n) space.

<!-- code: row_and_column_parities -->

## The general form

*Matrix updates that act on whole rows and columns: keep per-row and per-column aggregates.*

- 1252 Cells with Odd Values in a Matrix.
- 2482 Difference Between Ones and Zeros in Row and Column.
- 2718 Sum of Matrix After Queries.
- 73 Set Matrix Zeroes.

## Edge cases

- No operations (0).
- The same index twice (parities cancel).
- A 1 × 1 matrix (the cell is incremented twice per operation).

## Related problems

- 2482, 2718, 73.
