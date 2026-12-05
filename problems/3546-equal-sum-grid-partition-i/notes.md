## The task

Can one straight cut (between two rows, or between two columns) split the grid into two non-empty parts with the same sum?

## Background

**Running sums.** Add up the rows from the top. A cut below some row works if the rows above it hold exactly half of the total. Do the same with
columns.

## Approaches

### 1. Add up the rows from the top and the columns from the left; a cut works when the part before it holds exactly half of the total

**Complexity.** O(m · n).

<!-- code: running_row_and_column_sums -->

## The general form

*Equal-sum cuts: running sums, compared with half the total.*

- 3546 Equal Sum Grid Partition I.
- 3548 Equal Sum Grid Partition II.

## Edge cases

- An odd total (never works).
- A single cell (no cut possible).

## Related problems

- 3548, 1013.
