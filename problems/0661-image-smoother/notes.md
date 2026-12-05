## The task

Replace every cell of an image by the rounded-down average of the cell and its up to 8 neighbours (only the
neighbours that exist are counted).

## Background

A **3 × 3 box filter**. Two points need care.

**1. Read old values, write new values.** Every output depends on original inputs, so the result goes to a
separate matrix. (In place is possible by packing: the values fit in 8 bits, so the new value can be stored in
the higher bits of the same integer and shifted down at the end: the technique of problem 289, Game of Life.)

**2. The border.** Cells at the edge have 3 or 5 neighbours missing. Clamp the block's row and column ranges to
the matrix (`max(0, r − 1) … min(m − 1, r + 1)`) and divide by the number of cells actually summed. Clamping
the ranges is cleaner than testing each of the 9 offsets.

**Larger windows: prefix sums.** With a `(2k + 1) × (2k + 1)` window the direct method costs O(k²) per cell.
A 2-D prefix-sum table (problem 304) returns any rectangle sum from four entries:

```text
sum(r1..r2−1, c1..c2−1) = pre[r2][c2] − pre[r1][c2] − pre[r2][c1] + pre[r1][c1]
```

so the cost per cell is O(1) regardless of the window size: this is how box blurs are implemented, and it is
problem 1314 (Matrix Block Sum).

## Approaches

### 1. For each cell, average the cells of its 3 x 3 block that exist

**Complexity.** O(9·m·n) time.

**Choose it when** asked this question.

<!-- code: direct_neighbours -->

### 2. 2-D prefix sums; each block sum is four lookups

**Complexity.** O(m·n) time and space, independent of the window size.

**Choose it when** the window may be large.

<!-- code: prefix_sums_2d -->

## The general form

*Each output cell is a function of a neighbourhood of the input:*

- 661 Image Smoother (average of 3 × 3).
- 289 Game of Life (rule on 8 neighbours; in place with encoded states).
- 1314 Matrix Block Sum (window of radius k: prefix sums).
- 304 Range Sum Query 2D (the prefix table).
- 2373 Largest Local Values in a Matrix (maximum of 3 × 3).

## Edge cases

- A single cell, a single row, a single column.
- Corner cells (4 cells in the block) and edge cells (6).
- Maximum values (the sum of 9 values of 255 fits easily).

## Related problems

- 289 Game of Life, 1314 Matrix Block Sum, 304 Range Sum Query 2D - Immutable.
