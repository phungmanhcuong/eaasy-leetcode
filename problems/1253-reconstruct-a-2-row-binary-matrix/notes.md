## The task

Build a 0/1 matrix with **two rows** whose upper row sums to `upper`, lower row sums to `lower`, and whose
column `i` sums to `colsum[i]`. Return any such matrix, or an empty list if none exists.

## Background

**Do the forced cells first.**

- A column with sum **2** must have a 1 in both rows.
- A column with sum **0** has 0 in both rows.
- A column with sum **1** has a single 1, in either row. This is the only real choice.

**Then distribute the 1-columns.** After the 2-columns are placed, each row still needs some number of 1s.
Give each 1-column to the row that still needs more. At the end, both needs must be exactly 0.

**When is it impossible?**

- `upper + lower ≠ sum of colsum` (the totals disagree);
- the number of 2-columns is larger than `upper` or `lower` (a row would need a negative amount).

Both show up as a non-zero remainder at the end.

**Checking.** Many matrices can be valid. The tests check the row sums, the column sums and that all values
are 0 or 1.

**The same idea, "place forced items first, then fill the free ones":** 2122, 1605 (find a matrix with given
row and column sums: greedy with `min(row, col)`), 2397.

## Approaches

### 1. Columns with sum 2 put a 1 in both rows; columns with sum 1 go to the row that still needs more

**Complexity.** O(n) time, O(n) space for the output.

<!-- code: greedy_columns -->

## The general form

*Build a matrix from its row and column sums: forced cells first, then a greedy fill.*

- 1253 Reconstruct a 2-Row Binary Matrix.
- 1605 Find Valid Matrix Given Row and Column Sums.
- 2392 Build a Matrix With Conditions.

## Edge cases

- The totals do not match.
- Too many 2-columns for one of the rows.
- All columns zero.

## Related problems

- 1605, 2392.
