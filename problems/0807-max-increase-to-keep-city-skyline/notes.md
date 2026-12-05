## The task

`grid[r][c]` is the height of a building. The skyline seen from each of the four sides is the profile of the
tallest building in every row / column. Increase building heights as much as possible **without changing any
skyline**; return the total increase.

## Background

**What a skyline is.** Seen from the left or right, row `r` shows `max(row r)`; seen from the top or bottom,
column `c` shows `max(column c)`. The four views reduce to two arrays: `rowMax` and `colMax`.

**Each building has an independent upper bound.** Building `(r, c)` must not exceed the maximum of its row
(or that view would change) nor the maximum of its column:

```text
new height ≤ min(rowMax[r], colMax[c])
```

Raising **every** building exactly to that bound keeps all maxima unchanged: no building exceeds its row's or
its column's maximum, and the buildings that defined the maxima are untouched (for them the bound equals their
own height or more). Since the bounds do not interact, taking each one fully is optimal:

```text
answer = Σ ( min(rowMax[r], colMax[c]) − grid[r][c] )
```

**Two passes:** one to compute the maxima, one to sum. `zip(*grid)` transposes a matrix in Python, which makes
column aggregates one-liners.

**The pattern.** *Precompute a per-row and a per-column aggregate; every cell's answer is a function of its
row's and its column's values.* The same structure: 1380 (lucky numbers: row minimum that is a column maximum),
2482, 1582, 73 (set matrix zeroes by row and column flags).

## Approaches

### 1. Each building can grow up to the smaller of its row maximum and its column maximum

**Complexity.** O(n²) time, O(n) space.

<!-- code: row_and_column_maxima -->

## The general form

*Cell values from row and column aggregates:*

- 807 Max Increase to Keep City Skyline (min of row max and column max).
- 1380 Lucky Numbers in a Matrix (row min = column max).
- 2482 Difference Between Ones and Zeros in Row and Column.
- 73 Set Matrix Zeroes, 1582 Special Positions in a Binary Matrix.
- 2718, 2133 (row / column bookkeeping).

## Edge cases

- All heights equal (nothing can grow).
- A single building.
- One tall building in an otherwise empty city (the others are capped by 0 in one direction).

## Related problems

- 1380 Lucky Numbers in a Matrix, 2482, 73 Set Matrix Zeroes.
