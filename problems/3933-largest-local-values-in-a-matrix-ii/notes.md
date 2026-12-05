## The task

A non-zero cell with value `x` looks at every cell within `x` rows and `x` columns of it, except the four corner cells of that square. It is a *local
maximum* if none of those cells is bigger than `x`. Count the local maximums.

## Background

**The area as two rectangles.** The square without its corners is the union of a tall rectangle (all rows, the columns minus the two edge columns) and
a wide one (all columns, the rows minus the two edge rows). So "biggest value in the area" is the larger of two rectangle maximums.

**Rectangle maximums in O(1).** A 2D sparse table stores the maximum of every block of size `2^a × 2^b`. Any rectangle is covered by four such blocks
(they may overlap, which is fine for a maximum).

## Approaches

### 1. Build a 2D sparse table for rectangle maximums; the area a cell checks (a square without its four corners) is two overlapping rectangles, so each cell needs two O(1) maximum queries

**Complexity.** O(n · m · log n · log m) to build, O(1) per cell.

<!-- code: sparse_table_2d -->

## The general form

*Many rectangle-maximum questions on a fixed grid: a 2D sparse table.*

- 3933 Largest Local Values in a Matrix II.
- 2373 Largest Local Values in a Matrix.

## Edge cases

- A bigger value sitting exactly on a corner (ignored).
- Zeros (never counted).

## Related problems

- 2373.
