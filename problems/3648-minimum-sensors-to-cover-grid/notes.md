## The task

A sensor covers every cell within `k` steps in any direction, including diagonals: a square of side `2k + 1`. Return the fewest sensors that cover an
`n × m` grid.

## Background

**Rows and columns are separate.** The covered squares can tile the grid. Along the rows you need `ceil(n / (2k + 1))` of them and along the columns
`ceil(m / (2k + 1))`; fewer cannot reach every row or column.

## Approaches

### 1. One sensor covers a square of side 2k + 1, so the grid needs ceil(n / (2k + 1)) * ceil(m / (2k + 1)) sensors placed in a regular pattern

**Complexity.** O(1).

<!-- code: tile_the_grid -->

## The general form

*Cover a grid with squares: tile each direction on its own.*

- 3648 Minimum Sensors to Cover Grid.
- 2481 Minimum Cuts to Divide a Circle.

## Edge cases

- `k = 0` (one sensor per cell).

## Related problems

- 2481.
