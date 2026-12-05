## The task

Return the elements of an m × n matrix in spiral order: along the top row to the right, down the right column,
back along the bottom row, up the left column, and inwards.

## Background

Like problem 6, this is a **simulation**: the difficulty is not an idea but the bookkeeping, and the bugs are at
the edges (a single remaining row or column read twice, or not at all). Two bookkeeping schemes are standard for
grid walks:

1. **Boundaries.** Keep the rectangle not yet visited as `top, bottom, left, right`. Read one side, move its
   boundary inwards, go to the next side. The unvisited region is always a rectangle, which is the invariant.
2. **Direction vectors.** Keep a position and a direction index into `[(0,1), (1,0), (0,−1), (−1,0)]`; turning
   right is `d = (d + 1) % 4`. For a spiral the run lengths are known in advance:
   `n, m−1, n−1, m−2, n−2, …`: the horizontal and vertical lengths each shrink by one every time they are used.

The direction-vector array is the general tool for grid problems (flood fill, BFS on grids, robot walks); it is
worth having in the fingers.

## Approaches

### 1. Four boundaries that move inwards

After the top row and the right column are read, the remaining rectangle may be empty in one dimension. The two
`if` tests before the bottom row and the left column are what prevent reading a lone row or column a second time.

**Complexity.** Every cell is read once: O(m · n). Extra space O(1).

**Choose it when** asked this question; each line corresponds to a side of the rectangle.

<!-- code: shrink_boundaries -->

### 2. Walk with a direction vector and shrinking run lengths

Start just outside the grid, at `(0, −1)`, heading right. Walk `steps[d % 2]` cells, shorten that run length,
turn right; stop when the next run would be empty.

**Complexity.** The same. No special cases: a single row or column simply ends because the next run length is 0.

**Choose it when** you prefer one loop without edge tests, or the walk has to **write** (59 Spiral Matrix II) or
continue outside a grid (885 Spiral Matrix III).

<!-- code: direction_steps -->

## The general form

*Visit the cells of a grid in a prescribed geometric order:*

- 59 Spiral Matrix II (fill 1..n² in spiral order), 885 Spiral Matrix III, 2326 Spiral Matrix IV.
- 498 Diagonal Traverse: direction flips at the borders.
- 48 Rotate Image: the same ring-by-ring indexing.
- 6 Zigzag Conversion: the one-dimensional relative.

## Edge cases

- A single row, a single column, a single cell.
- Non-square matrices whose inner remainder is one row (wide) or one column (tall).

## Related problems

- 59 Spiral Matrix II, 885 Spiral Matrix III, 498 Diagonal Traverse, 48 Rotate Image.
