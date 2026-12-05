## The task

Start with an `n × n` grid of zeros. Each query adds 1 to every cell of a rectangle. Return the final grid.

## Background

**A difference array per row.** Adding 1 to columns `c1..c2` of a row is the same as +1 at `c1` and −1 at `c2 + 1`, then
taking a running sum along the row. Each query touches only its rows' two ends, not every cell.

(A full 2D difference array does each query in O(1) with four corner updates; the per-row version is simpler and fast
enough here.)

## Approaches

### 1. For each query, add +1 at the start column and -1 just after the end column in every affected row; a running sum along each row then gives the final grid

**Complexity.** O(q · n + n²).

<!-- code: difference_rows -->

## The general form

See [problem 1109](../1109-corporate-flight-bookings/README.md): many range additions: a difference array.

- 2536 Increment Submatrices by One.
- 1109 Corporate Flight Bookings.

## Edge cases

- Overlapping rectangles.

## Related problems

- 1109.
