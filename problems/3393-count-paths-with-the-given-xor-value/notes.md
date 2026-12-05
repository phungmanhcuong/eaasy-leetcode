## The task

Count the paths from the top-left to the bottom-right cell, moving only right or down, where the XOR of all cells on the path equals `k`.
Return the count modulo 10⁹ + 7.

## Background

**The XOR stays small.** Every cell is below 16, so the XOR of any path is below 16 too.

**Count paths per XOR value.** `ways[i][j][x]` is the number of paths to cell `(i, j)` whose XOR is `x`. A path reaches `(i, j)` from above or
from the left; XOR with the cell's value moves its count from `x` to `x ^ grid[i][j]`.

## Approaches

### 1. Every cell is below 16, so every XOR along a path is below 16; ways[i][j][x] = number of paths to (i, j) whose XOR is x, built from the cell above and the cell to the left

**Complexity.** O(m · n · 16).

<!-- code: xor_dp -->

## The general form

*Count grid paths with a condition on a small summary (sum mod k, XOR): add that summary to the DP state.*

- 3393 Count Paths With the Given XOR Value.
- 2435 Paths in Matrix Whose Sum Is Divisible by K.

## Edge cases

- A 1 × 1 grid.

## Related problems

- 2435.
