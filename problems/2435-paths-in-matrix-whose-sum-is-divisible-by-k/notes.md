## The task

Count the paths from the top-left to the bottom-right (moving only right or down) whose sum of values is divisible by `k`.
Return the count modulo 10⁹ + 7.

## Background

**Only the remainder matters.** For each cell, keep how many paths reach it with each remainder of the sum mod `k`. A cell
gets the paths from above and from the left, and its own value shifts every remainder.

**Memory.** One row at a time is enough: `n · k` numbers.

## Approaches

### 1. ways[r][c][m] = paths to cell (r, c) whose sum has remainder m mod k; each cell takes the ways from above and from the left, shifting the remainder by its own value

**Complexity.** O(m · n · k).

<!-- code: remainder_dp -->

## The general form

See [problem 62](../0062-unique-paths/README.md): grid path counting, with an extra state for the remainder.

- 2435 Paths in Matrix Whose Sum Is Divisible by K.
- 62 Unique Paths.

## Edge cases

- `k = 1` (every path counts).

## Related problems

- 62.
