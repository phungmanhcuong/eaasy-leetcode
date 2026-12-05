## The task

Cells hold `X`, `Y` or `.`. Count the submatrices that contain the top-left cell, have as many `X` as `Y`, and have at least one `X`.

## Background

**Top-left blocks.** Each counted submatrix is fixed by its bottom-right corner. Keep 2D prefix counts of `X` and of `Y`, and check each
corner.

## Approaches

### 1. Every counted submatrix is a block starting at the top-left corner; keep 2D prefix counts of X and of Y and count the blocks with equal counts and at least one X

**Complexity.** O(m · n).

<!-- code: two_prefix_sums -->

## The general form

See [problem 3070](../3070-count-submatrices-with-top-left-element-and-sum-less-than-k/README.md): blocks from the top-left corner: 2D
prefix sums.

- 3212 Count Submatrices With Equal Frequency of X and Y.
- 3070 Count Submatrices with Top-Left Element and Sum Less Than k.

## Edge cases

- No `X` at all (0).

## Related problems

- 3070.
