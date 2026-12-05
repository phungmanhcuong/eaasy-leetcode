## The task

Walk the grid in a zigzag: the first row left to right, the next right to left, and so on. Keep every second cell of the walk (the first, the
third, …). Return the kept values.

## Background

**Just walk it.** Build the zigzag order and keep the cells at even positions.

## Approaches

### 1. Walk the grid row by row, left to right on even rows and right to left on odd rows, and keep every second cell of that walk

**Complexity.** O(m · n).

<!-- code: walk_and_skip -->

## The general form

*Grid traversal orders: build the order, then filter it.*

- 3417 Zigzag Grid Traversal With Skip.
- 54 Spiral Matrix.

## Edge cases

- Rows of odd length (the skip carries over to the next row).

## Related problems

- 54.
