## The task

A matrix is *Toeplitz* if every diagonal running from top-left to bottom-right holds one repeated value.
Decide whether the given matrix is Toeplitz.

## Background

**Two ways to name a diagonal.**

- **Locally:** the cell before `(r, c)` on its diagonal is `(r − 1, c − 1)`. A diagonal is constant iff every
  cell equals its upper-left neighbour. One comparison per cell (outside the first row and column), no
  bookkeeping.
- **Globally:** all cells of one diagonal share the same `r − c`. (The anti-diagonals share `r + c`.) Use it as
  a key to group cells: here to remember the diagonal's value, elsewhere to bucket, sort or sum diagonals.

```text
r − c:    0  −1  −2            r + c:   0  1  2
          1   0  −1                     1  2  3
          2   1   0                     2  3  4
```

**The row view.** The local condition says: each row, shifted right by one, equals the row above. In Python:
`row[1:] == above[:-1]`.

**Follow-ups about limited memory.**

- *The matrix arrives row by row from disk and only one row fits in memory:* the local test needs only the
  previous row: keep it and compare.
- *Not even a full row fits:* compare the row with the previous one in chunks, with an overlap of one element
  between chunks.

The keys `r − c` and `r + c` are also what the N-Queens problems (51, 52) use to mark attacked diagonals.

## Approaches

### 1. Every cell must equal its upper-left neighbour

**Complexity.** O(m·n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: compare_upper_left -->

### 2. Remember one value per diagonal, keyed by row - column

**Complexity.** O(m·n) time, O(m + n) space.

**Choose it when** the cells arrive in arbitrary order.

<!-- code: group_by_diagonal -->

## The general form

*Work per diagonal of a matrix (key `r − c` or `r + c`):*

- 766 Toeplitz Matrix (constant diagonals).
- 498 Diagonal Traverse, 1424 Diagonal Traverse II (anti-diagonals by `r + c`).
- 1329 Sort the Matrix Diagonally (group by `r − c`, sort).
- 51 / 52 N-Queens (occupied diagonals).
- 2319 Check if Matrix Is X-Matrix.

## Edge cases

- A single row or a single column (every diagonal has one cell: true).
- Non-square matrices in both orientations.
- A mismatch far from the main diagonal.

## Related problems

- 498 Diagonal Traverse, 1329 Sort the Matrix Diagonally, 867 Transpose Matrix.
