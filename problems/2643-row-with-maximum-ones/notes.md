## The task

Return `[row, count]` for the row with the most 1s (the smallest row index on ties).

## Background

**Count each row's 1s** and keep the first row with the highest count.

## Approaches

### 1. Count the 1s in each row; keep the first row with the highest count

**Complexity.** O(m · n).

<!-- code: count_rows -->

## The general form

*Best row by a count: one pass, strict comparison for "first on ties".*

- 2643 Row With Maximum Ones.
- 1337 The K Weakest Rows in a Matrix.

## Edge cases

- All zeros (row 0, count 0).

## Related problems

- 1337.
