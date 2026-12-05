## The task

From cell `(i, j)` you may jump right to any of the next `grid[i][j]` cells in the row, or down to any of the next
`grid[i][j]` cells in the column. Return the fewest cells visited (start and end included) to reach the bottom-right, or
−1.

## Background

**BFS, but each cell reaches whole ranges.** Looking at every cell in every range would be too slow on big grids.

**Skip visited cells.** Once a cell is visited, it never needs to be looked at again. For every row keep a "next unvisited
column" pointer, and for every column a "next unvisited row" pointer, like union-find. Walking a range then only touches
unvisited cells, so each cell is handled about once. This is the same trick as
[problem 2612](../2612-minimum-reverse-operations/README.md).

## Approaches

### 1. BFS from the top-left; from a cell you can reach a range of cells to the right and a range below; keep, for every row and every column, a 'next unvisited' pointer so each cell is visited once

**Complexity.** O(m · n · α).

<!-- code: bfs_row_col_pointers -->

## The general form

See [problem 2612](../2612-minimum-reverse-operations/README.md): BFS where moves cover ranges: skip visited cells with
"next unvisited" pointers.

- 2617 Minimum Number of Visited Cells in a Grid.
- 2612 Minimum Reverse Operations.

## Edge cases

- One cell (1).
- No way through (−1).

## Related problems

- 2612.
