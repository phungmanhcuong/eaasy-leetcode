## The task

A matrix is given once. Answer many queries `sumRegion(row1, col1, row2, col2)`: the sum of the rectangle whose
top-left corner is `(row1, col1)` and bottom-right corner is `(row2, col2)`, in O(1) per query.

## Background

Problem 303 in two dimensions. The prefix aggregate is now the sum of a **block anchored at the top-left
corner**:

```text
S[r][c] = sum of the first r rows and first c columns            (S has an extra zero row and zero column)
```

**Building it: inclusion-exclusion.** The block ending at a cell is the block above, plus the block to the left,
minus their overlap (counted twice), plus the cell:

```text
S[r+1][c+1] = S[r][c+1] + S[r+1][c] − S[r][c] + matrix[r][c]
```

**Querying it: inclusion-exclusion again.** A rectangle is the big anchored block minus the part above it minus
the part to its left, plus the corner block that was subtracted twice:

```text
        col1        col2
      ┌──────┬───────────┐
      │  D   │     B     │  row1            region = (A+B+C+D) − (B+D) − (C+D) + D
      ├──────┼───────────┤
      │  C   │  region   │  row2
      └──────┴───────────┘

sum = S[row2+1][col2+1] − S[row1][col2+1] − S[row2+1][col1] + S[row1][col1]
```

Four lookups, independent of the size of the rectangle. The padding with a zero row and column removes every
"is this the first row / first column?" test.

**The principle** (add the singles, subtract the pairwise overlaps, add back the triple overlaps, …) is the
same inclusion-exclusion used for the area of two rectangles (problem 223) and for counting multiples of several
numbers. In `d` dimensions a box sum takes `2ᵈ` lookups.

**A middle way.** Keeping only a 1-D prefix array per row makes a query cost one subtraction per row of the
rectangle: O(rows). It is what one writes first, and enough when rectangles are flat.

## Approaches

### 1. Two-dimensional prefix sums; each query is four lookups

**Complexity.** O(m·n) to build, O(1) per query, O(m·n) memory.

**Choose it when** asked this question.

<!-- code: prefix_2d -->

### 2. A prefix sum per row; each query adds the rows

**Complexity.** O(m·n) to build, O(number of rows in the rectangle) per query.

**Choose it when** stepping from problem 303; then show the full 2-D table.

<!-- code: row_prefix -->

## The general form

See the table in [problem 303](../0303-range-sum-query-immutable/README.md). Two-dimensional prefix sums as a
tool inside other problems:

- 221 Maximal Square (approach 2), 1292 Maximum Side Length of a Square with Sum ≤ Threshold: test a square in
  O(1), binary search the side.
- 1314 Matrix Block Sum: one rectangle query per cell.
- 363 Max Sum of Rectangle No Larger Than K, 1074 Number of Submatrices That Sum to Target: fix two rows, reduce
  to a 1-D prefix problem.
- 308 Range Sum Query 2D - Mutable: a 2-D Fenwick tree when cells change.
- 2132 Stamping the Grid: 2-D prefix sums and a 2-D difference array together.

## Edge cases

- A region touching the first row or first column (the padding handles it).
- A region of one cell; the whole matrix.
- Negative values.

## Related problems

- 303 Range Sum Query - Immutable, 308 Range Sum Query 2D - Mutable, 1314 Matrix Block Sum, 221 Maximal Square.
