## The task

Count the rectangles (sub-matrices) that contain only 1s.

## Background

**Count each rectangle at its bottom-right corner.** Then every rectangle is counted exactly once.

**Heights per row.** For the current row, `height[c]` = how many 1s go straight up from this row in column
`c` (0 if this cell is 0). This is the "histogram" idea from
[problem 85](../0085-maximal-rectangle/README.md).

**Rectangles ending at cell (row, c).** Move left from column `c`, one column at a time, keeping the
**smallest** height seen. If the rectangle spans columns `left..c`, it can be 1, 2, …, up to that smallest
height tall: that is `smallest height` rectangles. Stop at a column with height 0.

**Size.** 150 × 150 × 150 ≈ 3.4 million steps. A monotonic stack makes it O(m · n), but it is not needed
here.

## Approaches

### 1. For each row, keep column heights of ones; for each cell, extend to the left keeping the smallest height: each step adds that many rectangles ending at this cell

**Complexity.** O(m · n²) time, O(n) space.

<!-- code: heights_then_extend_left -->

## The general form

*Rectangles in a 0/1 grid: turn each row into a histogram of heights.*

- 1504 Count Submatrices With All Ones.
- 85 Maximal Rectangle.
- 84 Largest Rectangle in Histogram.

## Edge cases

- All zeros (0).
- A single row (count the runs).

## Related problems

- 85, 84.
