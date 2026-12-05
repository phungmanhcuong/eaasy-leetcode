## The task

A robot starts in the top-left cell of an m × n grid and moves only right or down. How many different paths lead
to the bottom-right cell?

## Background

**Counting by the last step (grid DP).** Every path into a cell arrives from the cell above or from the cell to
the left, and those two sets of paths are disjoint. So

```text
ways[r][c] = ways[r-1][c] + ways[r][c-1],      ways = 1 along the first row and first column
```

This is the standard shape of grid dynamic programming: a cell's value from its upper and left neighbours,
filled row by row. The table is Pascal's triangle turned by 45°.

**Rolling array.** A row depends only on the row above. Keep one array and update it left to right: before the
update `ways[c]` still holds the value from the row above, and `ways[c−1]` already holds the current row's value.
Memory drops from O(m·n) to O(n).

**Counting by encoding (combinatorics).** Every path consists of exactly `m − 1` moves down and `n − 1` moves
right, in some order, and every order is a valid path. So a path *is* a choice of which of the `m + n − 2` moves
are the downward ones:

```text
paths = C(m + n − 2, m − 1)
```

Recognising when a count is "choose k positions out of N" turns a table into a formula.

## Approaches

### 1. Count paths cell by cell, one row kept

**Complexity.** Time O(m·n), space O(n).

**Choose it when** asked this question, and always when the grid has obstacles or weights (63, 64): the formula
dies there, the table does not.

<!-- code: dp_row -->

### 2. Closed form: a binomial coefficient

Compute `C(N, k)` with `k = min(m, n) − 1` by the product `∏ (N − k + i) / i`. Multiplying before dividing keeps
every intermediate value an integer (it is `C(N − k + i, i)`).

**Complexity.** O(min(m, n)) time, O(1) space. The answer is promised to fit in 32 bits; the intermediate product
needs 64.

**Choose it when** the grid is large and free of obstacles.

<!-- code: binomial -->

## The general form

*Count or optimise monotone paths in a grid:* `f[r][c]` from `f[r−1][c]` and `f[r][c−1]`, with a different
combine step:

| Problem | Combine |
|---|---|
| 62 Unique Paths | sum |
| 63 Unique Paths II | sum, 0 on obstacles |
| 64 Minimum Path Sum | `min` + cell value |
| 120 Triangle, 931 Minimum Falling Path Sum | `min` over the allowed predecessors |
| 174 Dungeon Game | `min`/`max` filled from the **end** backwards |
| 1143 LCS, 72 Edit Distance | the same grid shape on two strings |

## Edge cases

- A single row or a single column: one path.
- 1 × 1: one path (the empty one).
- Symmetry: (m, n) and (n, m) give the same count.

## Related problems

- 63 Unique Paths II, 64 Minimum Path Sum, 980 Unique Paths III (backtracking: all cells must be visited),
  118 Pascal's Triangle.
