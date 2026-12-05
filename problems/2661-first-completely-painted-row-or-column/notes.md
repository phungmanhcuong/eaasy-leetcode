## The task

`mat` holds the numbers 1 to `m · n`. Paint the cell of `arr[0]`, then `arr[1]`, and so on. Return the first index at which
some whole row or column is painted.

## Background

**Look up each number's cell** in a map built once. Count painted cells per row and per column; a row is complete when its
count reaches `n`, a column when it reaches `m`.

## Approaches

### 1. Remember where each value sits in the matrix; as values are painted, count painted cells per row and per column; stop at the first row or column that becomes full

**Complexity.** O(m · n).

<!-- code: row_col_counts -->

## The general form

*Bingo-style checks: value → cell map, then counters per row and column.*

- 2661 First Completely Painted Row or Column.
- 1275 Find Winner on a Tic Tac Toe Game.

## Edge cases

- A one-row matrix.

## Related problems

- 1275.
