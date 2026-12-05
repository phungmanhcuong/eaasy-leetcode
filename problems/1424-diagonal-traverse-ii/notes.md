## The task

The rows of `nums` can have different lengths. Read the elements diagonal by diagonal: first the diagonal
with `row + col = 0`, then `1`, and so on; within a diagonal go from the bottom-left up to the top-right.

## Background

**All elements of one diagonal have the same `row + col`.** So put each element into a bucket keyed by
`row + col`.

**Order inside a bucket.** We want lower rows first. Visiting the rows from bottom to top fills every bucket
in exactly that order.

**Why not walk the full rectangle?** The rows can be very uneven (one row of 10⁵ elements and many short
ones); walking every (row, col) of the bounding rectangle could be 10¹⁰ steps. Buckets only touch real
elements.

**A BFS alternative:** start at (0, 0); from each cell go down (only from column 0) and right. A queue then
produces the cells diagonal by diagonal in the right order.

## Approaches

### 1. Elements on one diagonal share row + col; walk the rows from bottom to top and append each element to its diagonal's bucket

**Complexity.** O(total number of elements).

<!-- code: bucket_by_diagonal -->

## The general form

*Diagonals of a grid: group by `row + col` (anti-diagonals) or `row − col`.*

- 1424 Diagonal Traverse II.
- 498 Diagonal Traverse.
- 1329 Sort the Matrix Diagonally.

## Edge cases

- One row, one column.
- Very uneven row lengths.

## Related problems

- 498, 1329.
