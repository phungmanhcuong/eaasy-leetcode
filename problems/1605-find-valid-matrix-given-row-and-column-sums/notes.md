## The task

Given the sum of every row and every column, build any matrix of non-negative integers with those sums. (The
sums always allow at least one answer.)

## Background

**Fill each cell with as much as allowed.** Put `min(what the row still needs, what the column still needs)`
into the cell, then subtract it from both. Each step uses up a row or a column completely, and the totals of
rows and columns are equal, so everything works out exactly.

**Checking.** Many matrices are correct: the tests check the sums and that no value is negative.

## Approaches

### 1. Fill cells one by one with min(what the row still needs, what the column still needs), then subtract it from both

**Complexity.** O(m · n).

<!-- code: greedy_min -->

## The general form

*Build something that meets row and column totals: greedy, taking as much as both limits allow.*

- 1605 Find Valid Matrix Given Row and Column Sums.
- 1253 Reconstruct a 2-Row Binary Matrix.

## Edge cases

- All sums zero.
- One row or one column.

## Related problems

- 1253.
