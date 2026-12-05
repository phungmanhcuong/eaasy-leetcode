## The task

A grid holds the numbers 0 to `m·n − 1`. A path starts anywhere in the first row and moves down one row at a time, to any
column. Moving from a cell with value `v` to column `c` of the next row costs `moveCost[v][c]`. The path's cost is the sum
of its cells' values plus its move costs. Return the cheapest path.

## Background

**Row-by-row DP.** Keep the cheapest cost of a path ending at each cell of the current row. For a cell in the next row,
try coming from every cell of the current row. Note that move costs are looked up by the **value** of the cell you leave,
not its position.

## Approaches

### 1. cost[c] = cheapest path ending at column c of the current row; for the next row, try coming from every column of this row, paying the move cost plus the new cell's value

**Complexity.** O(m · n²).

<!-- code: row_dp -->

## The general form

See [problem 931](../0931-minimum-falling-path-sum/README.md): falling paths through a grid, one row at a time.

- 2304 Minimum Path Cost in a Grid.
- 931 Minimum Falling Path Sum.

## Edge cases

- Two rows.

## Related problems

- 931.
