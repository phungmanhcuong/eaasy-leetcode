## The task

`grid[i][j]` cubes are stacked on cell `(i, j)`. Return the total area of the three orthogonal projections
(shadows) of the shape: onto the xy-, yz- and zx-planes.

## Background

**Each projection is a simple aggregate.**

| View | What is seen | Area |
|---|---|---|
| from above | every cell that holds at least one cube | number of cells with `grid[i][j] > 0` |
| from the side | for each row, its tallest tower | Σ of row maxima |
| from the front | for each column, its tallest tower | Σ of column maxima |

A shadow ignores what is hidden behind: only the tallest tower in each line of sight matters. That is why
maxima appear, and why the height of a tower does not matter for the top view (only whether it exists).

**One pass over a square grid.** For index `i`, the inner loop can read `grid[i][j]` (row `i`) and
`grid[j][i]` (column `i`) together, computing both maxima at once. `zip(*grid)` gives the columns in Python.

**Compare with the skyline problem (807)**, which uses the same two families of maxima to bound how much each
tower may grow, and with 892 (surface area), where hidden faces between neighbouring towers are subtracted
instead.

## Approaches

### 1. Top view: non-empty cells; front view: column maxima; side view: row maxima

**Complexity.** O(n²) time, O(1) space.

<!-- code: three_projections -->

## The general form

See [problem 807](../0807-max-increase-to-keep-city-skyline/README.md): row and column aggregates.

- 883 Projection Area of 3D Shapes.
- 892 Surface Area of 3D Shapes (faces minus the hidden contacts).
- 807 Max Increase to Keep City Skyline.
- 463 Island Perimeter (edges minus shared edges).
- 1380 Lucky Numbers in a Matrix.

## Edge cases

- Empty cells (they do not contribute to the top view).
- A single tower.
- An entirely empty grid (0).

## Related problems

- 892 Surface Area of 3D Shapes, 807, 463 Island Perimeter.
