## The task

Replace every −1 in the matrix with the largest number in its column.

## Background

**Two passes.** First find each column's largest number. Then replace the −1s.

## Approaches

### 1. Find the largest number in each column, then replace every -1 with its column's largest number

**Complexity.** O(m · n).

<!-- code: fill_with_column_max -->

## The general form

*Fill gaps from a summary of the row or column: compute the summary first.*

- 3033 Modify the Matrix.
- 1572 Matrix Diagonal Sum.

## Edge cases

- Several −1s in one column.

## Related problems

- 1572.
