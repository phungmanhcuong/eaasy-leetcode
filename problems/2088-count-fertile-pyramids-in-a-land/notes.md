## The task

In a grid of 0s and 1s, a *pyramid* of height `h ≥ 2` has its top at one cell, then rows of 3, 5, 7, … cells below it,
all 1s. An *inverse pyramid* is the same shape upside down. Count both kinds.

## Background

**Tallest pyramid with its top at each cell.** A pyramid of height `h` with top `(r, c)` is the top cell plus three
overlapping pyramids of height `h − 1` with tops at `(r + 1, c − 1)`, `(r + 1, c)` and `(r + 1, c + 1)`. So:

```text
h[r][c] = 1 + min(h[r+1][c-1], h[r+1][c], h[r+1][c+1])   (if the cell is 1)
```

A top with tallest height `h` gives `h − 1` pyramids (heights 2 to `h`).

**Inverse pyramids:** run the same count on the grid flipped upside down.

## Approaches

### 1. For each cell, the tallest pyramid with its top there is 1 + the smallest of the three tallest pyramids starting one row below (left, middle, right); a top with height h gives h - 1 pyramids; do it again upside down

**Complexity.** O(m · n).

<!-- code: pyramid_heights -->

## The general form

See [problem 221](../0221-maximal-square/README.md): the biggest shape at a cell is 1 + the smallest of its neighbours'
shapes.

- 2088 Count Fertile Pyramids in a Land.
- 221 Maximal Square.
- 1277 Count Square Submatrices with All Ones.

## Edge cases

- One row (no pyramids).

## Related problems

- 221, 1277.
