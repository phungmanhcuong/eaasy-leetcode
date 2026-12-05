## The task

You may reorder the **columns** of a 0/1 matrix however you like. Return the area of the largest rectangle of
all 1s you can get.

## Background

**Heights per row.** For the current row, `height[c]` = how many 1s stack up in column `c` ending at this row
(as in [problem 85](../0085-maximal-rectangle/README.md)).

**Reordering columns = sorting the heights.** Since columns can move freely, put the tallest ones side by
side. After sorting heights from tallest to shortest, the `i`-th one (counting from 1) gives a rectangle of
width `i` and height equal to that `i`-th height. Take the best over every row and every `i`.

## Approaches

### 1. For each row, compute how many 1s stack up in each column ending at that row; sort those heights from tallest; the i-th tallest makes a rectangle of height h times width i + 1

**Complexity.** O(m · n log n) time, O(n) space.

<!-- code: sorted_heights -->

## The general form

*Rectangles of 1s: turn each row into column heights; if columns can be reordered, sort them.*

- 1727 Largest Submatrix With Rearrangements.
- 85 Maximal Rectangle.
- 1504 Count Submatrices With All Ones.

## Edge cases

- All zeros (0).
- A single row.

## Related problems

- 85, 1504.
