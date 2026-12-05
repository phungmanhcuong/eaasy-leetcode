## The task

Each round, remove the largest number from every row, and add the largest of those removed numbers to the score. Repeat
until the matrix is empty.

## Background

**This is [problem 2500](../2500-delete-greatest-value-in-each-row/README.md) again.** Sort every row; then each round
removes one column, and the round's points are that column's largest value.

## Approaches

### 1. Each round removes the largest number of every row; sorting each row lines those up in columns, so add up the largest value of each column

**Complexity.** O(m · n log n).

<!-- code: sorted_rows -->

## The general form

See [problem 2500](../2500-delete-greatest-value-in-each-row/README.md): sort the rows so rounds become columns.

- 2679 Sum in a Matrix.
- 2500 Delete Greatest Value in Each Row.

## Edge cases

- One cell.

## Related problems

- 2500.
