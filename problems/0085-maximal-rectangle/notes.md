## The task

A grid holds `'0'` and `'1'` characters. Return the area of the largest rectangle that contains only `'1'`s.

## Background

**Reduce two dimensions to one.** A rectangle of 1s has a bottom row. Fix that row and look upwards: above each
column stands a pile of consecutive 1s ending in this row. Those pile heights form a **histogram**, and a
rectangle of 1s with its bottom edge on this row is exactly a rectangle inside that histogram. So

```text
answer = max over rows r of  largestRectangleInHistogram(heights for row r)
```

and the histogram problem is [problem 84](../0084-largest-rectangle-in-histogram/README.md), solved in O(n) with a
monotonic stack.

**Maintaining the histograms** costs O(1) per cell when going down row by row:

```text
heights[c] = heights[c] + 1   if matrix[r][c] == '1'
           = 0                otherwise          (a 0 breaks the pile completely)
```

"Fix one dimension, then solve a known one-dimensional problem on the rest" is a general strategy for grid
problems: maximum-sum submatrix is Kadane (53) on column sums between two fixed rows; counting square or
rectangular submatrices uses the same pile heights.

## Approaches

### 1. A histogram per row, solved with a monotonic stack

**Complexity.** `m` rows, each O(n) to update and O(n) to solve: O(m·n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: histogram_per_row -->

### 2. Run lengths to the left, then look upwards

For every cell compute the number of consecutive 1s ending there in its row. For a cell taken as the bottom-right
corner, walk upwards: the rectangle's width is the minimum run length met so far, its height the number of rows
walked.

**Complexity.** O(m) per cell: O(m²·n) time (200 × 200 grid: 8 million steps), O(m·n) space.

**Choose it when** you have not met the histogram reduction yet, or as the reference version; it needs nothing
but arrays.

<!-- code: dp_widths -->

## The general form

*Largest or countable axis-parallel shape of 1s in a binary grid:*

| Problem | Per-cell quantity | Then |
|---|---|---|
| 85 Maximal Rectangle | pile height | largest rectangle in each row's histogram |
| 221 Maximal Square | side of the largest square ending here = 1 + min(up, left, diagonal) | maximum |
| 1277 Count Square Submatrices | the same quantity | sum |
| 1504 Count Submatrices With All Ones | pile height | a monotonic stack that counts instead of maximising |
| 363 Max Sum of Rectangle No Larger Than K | column sums between two rows | 1-D problem on the sums |

## Edge cases

- All zeros; a single cell.
- A single row or column.
- Shapes that are connected but not rectangular (L shapes, rings).

## Related problems

- 84 Largest Rectangle in Histogram, 221 Maximal Square, 1504 Count Submatrices With All Ones.
