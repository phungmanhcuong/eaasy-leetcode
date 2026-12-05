## The task

Count the submatrices that contain the top-left cell and have a sum of at most `k`.

## Background

**Each such submatrix is a top-left block,** fixed by its bottom-right corner. Its sum is a 2D prefix sum:
`pre[i][j] = cell + pre[up] + pre[left] − pre[up-left]`. Build them all and count the ones at most `k`.

## Approaches

### 1. Every counted submatrix starts at the top-left corner, so it is a 2D prefix sum; build them all and count the ones at most k

**Complexity.** O(m · n).

<!-- code: prefix_from_corner -->

## The general form

*Sums of rectangles: 2D prefix sums.*

- 3070 Count Submatrices with Top-Left Element and Sum Less Than k.
- 304 Range Sum Query 2D - Immutable.

## Edge cases

- The top-left cell alone is above `k` (0).

## Related problems

- 304.
