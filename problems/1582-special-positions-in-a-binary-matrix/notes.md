## The task

A cell with a 1 is *special* if every other cell in its row and in its column is 0. Count the special cells.

## Background

**Count first, then check.** Count the 1s in each row and each column. A 1 is special exactly when its row
has one 1 and its column has one 1.

## Approaches

### 1. Count the 1s in every row and column; a 1 is special when its row count and its column count are both 1

**Complexity.** O(m · n) time, O(m + n) space.

<!-- code: count_rows_cols -->

## The general form

*Per-row and per-column summaries, then a check per cell.*

- 1582 Special Positions in a Binary Matrix.
- 1380 Lucky Numbers in a Matrix.

## Edge cases

- No 1s.
- A row with several 1s.

## Related problems

- 1380.
