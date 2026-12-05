## The task

Reshape an `m × n` matrix into an `r × c` matrix, filling it with the same elements in row-by-row reading
order. If the element counts differ, return the original matrix.

## Background

**A matrix is a flat sequence with a rule for line breaks.** In row-major (reading) order, the cell `(i, j)` of
a matrix with `n` columns is element number

```text
k = i · n + j          and conversely      i = k / n,   j = k mod n
```

Reshaping keeps `k` and changes only the number of columns: the k-th element moves from `(k / n, k mod n)` to
`(k / c, k mod c)`. One loop over `k` does the whole job, with no nested loops and no separate row/column
counters to keep in step.

**Feasibility:** the total number of cells must match, `m · n = r · c`.

This index mapping is worth having at one's fingertips; it is how multi-dimensional arrays are laid out in
memory, and it turns many 2-D problems into 1-D ones:

- binary search in a sorted matrix (74) treats the matrix as one sorted array via `k → (k / n, k mod n)`;
- a grid cell can be encoded as one integer for hash sets and union-find (`r · cols + c`);
- shifting or rotating a grid (1260) is index arithmetic on `k`.

## Approaches

### 1. Map every cell through its row-major index: k -> (k / c, k % c)

**Complexity.** O(m·n) time, O(1) extra space besides the result.

<!-- code: index_mapping -->

## The general form

*Flatten two indices into one and back:*

- 566 Reshape the Matrix.
- 74 Search a 2D Matrix (binary search over k).
- 1260 Shift 2D Grid, 2022 Convert 1D Array Into 2D Array.
- 200 / 305 islands with union-find (cell id = r · n + c).
- 36 Valid Sudoku (box index = (r / 3) · 3 + c / 3).

## Edge cases

- An impossible reshape (return the input).
- The same shape as the input.
- A single row or a single column as source or target.

## Related problems

- 74 Search a 2D Matrix, 2022 Convert 1D Array Into 2D Array, 1260 Shift 2D Grid, 867 Transpose Matrix.
