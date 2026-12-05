## The task

A *falling path* through an `n × n` matrix starts anywhere in the first row and moves one row down per step,
to the same column or a neighbouring one. Return the minimum possible sum of a falling path.

## Background

**Grid DP with three predecessors.** Let `best[r][c]` be the cheapest path ending at `(r, c)`:

```text
best[0][c] = matrix[0][c]
best[r][c] = matrix[r][c] + min(best[r−1][c−1], best[r−1][c], best[r−1][c+1])     (existing columns only)
answer     = min over the last row
```

Optimal substructure: the path to `(r, c)` consists of the best path to one of the cells above plus this
cell.

**Why greedy fails.** Taking the smallest neighbour at each step can walk into an expensive region (case 5):
only the DP compares complete paths.

**Space.** A row depends only on the previous row: two arrays of length `n`. (Updating one array in place
needs the old value of the left neighbour saved.)

**The family.** 120 (triangle: two predecessors), 64 (minimum path sum: up or left), 1289 (falling path II:
any *different* column, solved by keeping the two smallest values of the previous row), 1937 (maximum points
with a column-distance penalty).

## Approaches

### 1. Row by row: the best path sum ending in each cell is its value plus the smallest of the three cells above

**Complexity.** O(n²) time, O(n) space.

<!-- code: row_by_row -->

## The general form

*Layered grid DP: `best[row][c] = cost + min over allowed predecessors in the previous row`.*

| Problem | Predecessors |
|---|---|
| 931 Minimum Falling Path Sum | columns c − 1, c, c + 1 |
| 120 Triangle | c − 1, c |
| 64 Minimum Path Sum | above, left |
| 1289 Minimum Falling Path Sum II | every column except c (two smallest of the row) |
| 1937 Maximum Number of Points with Cost | all columns with a distance penalty (left / right sweeps) |

## Edge cases

- A `1 × 1` matrix.
- Border columns (two predecessors only).
- Negative values.

## Related problems

- 120 Triangle, 64 Minimum Path Sum, 1289 Minimum Falling Path Sum II.
