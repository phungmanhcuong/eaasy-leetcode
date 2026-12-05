## The task

Return the elements of an `m × n` matrix in **diagonal zig-zag order**: start at the top-left, go up-right along
the first anti-diagonal, down-left along the next, and so on.

## Background

**The invariant: cells of one anti-diagonal share `r + c`.** Diagonal number `d` consists of the cells with
`r + c = d`, for `d = 0 … m + n − 2`. The traversal visits the diagonals in order of `d`, alternating the
direction: **even `d` upwards** (row decreasing), **odd `d` downwards**.

**Diagonal by diagonal.** For a given `d`, the rows on it range from `max(0, d − (n − 1))` to `min(m − 1, d)`
(the column `d − r` must stay inside `0 … n − 1`). Loop over that range in one direction or the other. No
simulation of movement is needed, and the bounds formula takes care of every matrix shape.

**Simulating the walk.** Move one cell at a time with a direction flag; when the next step would leave the
matrix, slide along the border and flip the direction. The order of the border tests matters at the corners:

- going **up**: test the **right** border before the top (at the top-right corner the walk must go *down*, not
  right);
- going **down**: test the **bottom** border before the left (at the bottom-left corner it must go *right*).

Getting these two priorities wrong is the standard bug, and it only shows on non-square matrices: test with a
single row, a single column, and wide and tall rectangles.

**Related invariants.** Cells of a *main* diagonal share `r − c` (problems 1329, 766); together `r + c` and
`r − c` identify both diagonals through a cell (N-Queens, problem 51).

## Approaches

### 1. Walk cell by cell, bouncing off the borders

**Complexity.** O(m·n) time, O(1) extra space.

**Choose it when** asked to simulate; mind the corner priorities.

<!-- code: simulate_direction -->

### 2. For each diagonal r + c = d, list its cells and reverse every other one

**Complexity.** O(m·n) time, O(1) extra space.

**Choose it when** you prefer bounds computed by formula to movement rules.

<!-- code: diagonal_by_diagonal -->

## The general form

*Matrix traversals organised by an index invariant:*

| Problem | Group | Invariant |
|---|---|---|
| 498 Diagonal Traverse, 1424 Diagonal Traverse II | anti-diagonals | r + c |
| 1329 Sort the Matrix Diagonally, 766 Toeplitz Matrix | main diagonals | r − c |
| 54 / 59 Spiral Matrix | rings | min distance to the border |
| 48 Rotate Image, 867 Transpose Matrix | index maps | (r, c) → (c, n − 1 − r), (c, r) |
| 6 Zigzag Conversion | a 1-D zig-zag | position modulo the period |

## Edge cases

- A single row or a single column (every diagonal has one cell).
- Non-square matrices (the corner rules).
- A 1 × 1 matrix.

## Related problems

- 54 Spiral Matrix, 1424 Diagonal Traverse II, 1329 Sort the Matrix Diagonally, 6 Zigzag Conversion.
