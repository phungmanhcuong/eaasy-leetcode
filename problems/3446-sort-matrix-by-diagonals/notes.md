## The task

Sort each diagonal (top-left to bottom-right) of a square grid: diagonals in the bottom-left half, including the middle one, go from large to
small; diagonals in the top-right half go from small to large.

## Background

**Name each diagonal by `i − j`.** All its cells share that value. `i − j ≥ 0` is the bottom-left half. Collect the values, sort, write back.

## Approaches

### 1. Cells on one diagonal share i - j; collect each diagonal, sort it (descending when i - j >= 0, the bottom-left part; ascending otherwise), and write it back in order

**Complexity.** O(n² log n).

<!-- code: sort_each_diagonal -->

## The general form

*Diagonal work in a grid: group cells by `i − j` (or `i + j` for anti-diagonals).*

- 3446 Sort Matrix by Diagonals.
- 1329 Sort the Matrix Diagonally.

## Edge cases

- A 1 × 1 grid.

## Related problems

- 1329.
