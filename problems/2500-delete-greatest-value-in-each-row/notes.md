## The task

Each round, remove the largest value from every row, and add the largest of those removed values to the answer. Repeat
until the grid is empty.

## Background

**Sort each row.** Then round 1 removes the last column, round 2 the column before it, and so on. So each round's points
are the largest value in one column. Add up the column maximums.

## Approaches

### 1. Each round removes every row's current largest; sorting each row lines those up in columns, so the answer is the sum of each column's maximum

**Complexity.** O(m · n log n).

<!-- code: sorted_columns -->

## The general form

*Repeatedly remove each row's largest: sort the rows; rounds become columns.*

- 2500 Delete Greatest Value in Each Row.
- 2373 Largest Local Values in a Matrix.

## Edge cases

- One cell.

## Related problems

- 2373.
