## The task

Replace every number in a matrix by its *rank*: a positive integer such that, within each row and each
column, smaller numbers get smaller ranks, equal numbers get equal ranks, and the ranks are as small as
possible.

## Background

**Give out ranks from the smallest value up.** When we reach a value, every smaller value already has its
rank. A cell's rank must be one more than the highest rank already used in its row and in its column.

**Equal values that share a row or column must share a rank.** And this spreads: if `A` and `B` are equal and
in the same row, and `B` and `C` are equal and in the same column, then `A`, `B` and `C` all need the same
rank. So group them with union-find. A neat way: for the current value, join each cell's **row** with its
**column**; cells whose rows and columns end up connected are in one group.

**One rank per group.** The group's rank is the largest "highest rank so far + 1" over all its cells. Then
record it as the new highest rank of those rows and columns.

**Related:** 1331 (rank transform of an array), 1632 is its 2-D version.

## Approaches

### 1. Handle cells from the smallest value up; equal values in the same row or column must share a rank, so join them with union-find; each group's rank is 1 + the highest rank already used in any of its rows or columns

**Complexity.** O(m · n · log(m · n)) for sorting, plus nearly linear union-find work.

<!-- code: sorted_groups_union -->

## The general form

*Assign the smallest numbers that respect "less than" and "equal" rules: process values in order, group the
equal ones with union-find.*

- 1632 Rank Transform of a Matrix.
- 1331 Rank Transform of an Array.

## Edge cases

- All values equal (all rank 1).
- Equal values linked through a chain of rows and columns.

## Related problems

- 1331.
