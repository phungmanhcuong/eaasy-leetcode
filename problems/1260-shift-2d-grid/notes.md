## The task

Shift a grid `k` times. One shift moves every value one cell to the right; the value at the end of a row
moves to the start of the next row, and the very last value moves to the top-left cell.

## Background

**The shift is a rotation of the grid read row by row.** Read the grid as one long list of `m · n` values,
row after row. One shift moves every value one place along this list, and the last value wraps around to
the front. So `k` shifts move the value at position `p` to position

```text
(p + k) mod (m · n)
```

**Back to rows and columns.** Position `p` is row `p / n`, column `p % n`.

**Large k.** After `m · n` shifts the grid is back where it started. Only `k mod (m · n)` matters.

**The same trick, "flatten, then work with one index":** 189 (rotate array), 74 (search a 2D matrix as one
sorted list), 566 (reshape the matrix).

## Approaches

### 1. Treat the grid as one list of m * n cells; the cell at position p moves to position (p + k) mod (m * n)

**Complexity.** O(m · n) time and space.

<!-- code: flat_index -->

## The general form

*A 2D grid read row by row is a 1D list: index p ↔ (p / n, p % n).*

- 1260 Shift 2D Grid.
- 189 Rotate Array.
- 566 Reshape the Matrix.
- 74 Search a 2D Matrix.

## Edge cases

- `k = 0` or a multiple of `m · n` (unchanged).
- A single row or a single column.
- `k` larger than the number of cells.

## Related problems

- 189 Rotate Array, 566, 74.
