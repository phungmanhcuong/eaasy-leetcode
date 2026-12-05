## The task

Shift each row of a square grid left by its amount (wrapping around), then shift each column up by its amount. Return the grid.

## Background

**Read from the shifted place.** After shifting row `i` left by `k`, its column `j` holds what used to be in column `(j + k) mod n`. Columns work the
same way upwards. Build a new grid for each step.

## Approaches

### 1. Build the grid after the row shifts (the new [i][j] is the old [i][(j + shift) % n]), then do the same for the columns

**Complexity.** O(n²).

<!-- code: shift_rows_then_columns -->

## The general form

*Cyclic shifts: compute where each new cell reads from, with mod.*

- 4052 Cyclically Shift Rows and Columns.
- 1260 Shift 2D Grid.

## Edge cases

- Shift 0 (unchanged).

## Related problems

- 1260.
