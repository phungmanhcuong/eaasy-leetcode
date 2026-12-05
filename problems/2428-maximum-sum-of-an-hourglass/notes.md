## The task

An *hourglass* is a 3 × 3 block without the left and right cells of its middle row (7 cells). Return the largest hourglass
sum in the grid.

## Background

**Try every position.** For each top-left corner, add the top row, the middle cell and the bottom row.

## Approaches

### 1. Try every top-left corner of a 3 x 3 block; the hourglass is the top row, the middle cell and the bottom row

**Complexity.** O(m · n).

<!-- code: every_hourglass -->

## The general form

*A fixed shape slid over a grid: loop over its corner.*

- 2428 Maximum Sum of an Hourglass.
- 2373 Largest Local Values in a Matrix.

## Edge cases

- A 3 × 3 grid (one hourglass).

## Related problems

- 2373.
