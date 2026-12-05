## The task

Flip the `k × k` square whose top-left corner is `(x, y)` upside down (its rows in reverse order). Return the grid.

## Background

**Swap rows from the outside in.** Swap the square's top row with its bottom row (only the `k` cells inside the square), then the next pair, until
they meet.

## Approaches

### 1. Inside the k x k square, swap its top row piece with its bottom row piece, then the next pair inward, until the middle

**Complexity.** O(k²).

<!-- code: swap_row_pieces -->

## The general form

*Reverse something in place: swap from both ends towards the middle.*

- 3643 Flip Square Submatrix Vertically.
- 48 Rotate Image.

## Edge cases

- `k = 1` (nothing changes).

## Related problems

- 48.
