## The task

Write the values of a linked list into an `m × n` grid in spiral order (clockwise from the top-left). Cells left over get
−1.

## Background

**Walk the spiral.** Start going right; when the next cell is outside the grid or already filled, turn right. Since
unfilled cells hold −1 and list values are never −1, "already filled" is easy to check.

## Approaches

### 1. Fill a grid of -1s; walk in a spiral (right, down, left, up), turning when the next cell is outside or already filled, writing the list values until the list ends

**Complexity.** O(m · n).

<!-- code: turn_at_walls -->

## The general form

See [problem 59](../0059-spiral-matrix-ii/README.md): spiral walks turn at walls and at visited cells.

- 2326 Spiral Matrix IV.
- 59 Spiral Matrix II.

## Edge cases

- The list is shorter than the grid (−1 cells).
- One row.

## Related problems

- 59.
