## The task

For each cell, return (1s in its row) + (1s in its column) − (0s in its row) − (0s in its column).

## Background

**Count the 1s per row and per column once.** A line of length `L` with `x` ones has `L − x` zeros, so ones minus zeros
is `2x − L`. Each cell then adds its row's value and its column's value.

## Approaches

### 1. Count the 1s in each row and column; ones minus zeros for a cell is onesRow + onesCol - zerosRow - zerosCol, and zeros = length - ones

**Complexity.** O(m · n).

<!-- code: count_ones -->

## The general form

*Per-cell answers from whole rows and columns: count each row and column once.*

- 2482 Difference Between Ones and Zeros in Row and Column.
- 2352 Equal Row and Column Pairs.

## Edge cases

- A single row.

## Related problems

- 2352.
