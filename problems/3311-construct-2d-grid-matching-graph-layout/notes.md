## The task

A graph is secretly a grid: its nodes can be placed in a rectangle so that edges join exactly the side-by-side cells. Return any such
layout.

## Background

**Corners stand out.** In a grid, corner cells have the fewest neighbours (2, or 1 if the grid is a single row).

**Build the first row.** Start at a corner. Keep stepping to the unused neighbour with the fewest neighbours: that keeps us on the edge of the
grid. Stop when we reach another corner. (If the grid is a single row, the whole path is the row.)

**Build the other rows.** Each cell in the next row is the one unused neighbour of the cell above it.

**Checking.** Any valid layout is accepted: the checker rebuilds the edges from the grid and compares.

## Approaches

### 1. Corners have the fewest neighbours; build the first row from a corner by always stepping to the unused neighbour with the fewest neighbours, stopping at the next corner; every later cell is the one unused neighbour of the cell above it

**Complexity.** O(n + e).

<!-- code: row_by_row -->

## The general form

*Rebuild a shape from its graph: find the special nodes (here corners) by their degree, then grow row by row.*

- 3311 Construct 2D Grid Matching Graph Layout.
- 1743 Restore the Array From Adjacent Pairs.

## Edge cases

- A single row (a path).
- Two rows.

## Related problems

- 1743.
