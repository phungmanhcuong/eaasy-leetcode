## The task

A *lucky number* is the smallest value in its row and the largest value in its column. All values are
different. Return the lucky numbers.

## Background

**Precompute row minimums and column maximums.** Then a value is lucky when it equals both. Because all
values are different, the lucky numbers are simply the values that appear in both the set of row minimums
and the set of column maximums.

**There is at most one lucky number.** If `a` (in row 1, column 1) and `b` (in row 2, column 2) were both
lucky, then with `x` the cell in row 1, column 2: `a < x` (a is the row-1 minimum) and `x < b` (b is the
column-2 maximum), so `a < b`. Swapping the roles gives `b < a` the same way. Both cannot hold.

**Related:** 1582 (special positions), 1267.

## Approaches

### 1. Compute the minimum of each row and the maximum of each column; a lucky number is both

**Complexity.** O(m · n) time, O(m + n) space.

<!-- code: row_min_col_max -->

## The general form

*Per-row and per-column summaries, then a check per cell.*

- 1380 Lucky Numbers in a Matrix.
- 1582 Special Positions in a Binary Matrix.
- 1267 Count Servers that Communicate.

## Edge cases

- No lucky number (empty).
- A single cell (it is lucky).

## Related problems

- 1582, 1267.
