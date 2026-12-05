## The task

Every row and every column of the grid is sorted from largest to smallest. Count the negative numbers.

## Background

**Walk a staircase from the bottom-left corner.**

- If the cell is **negative**, everything to its right in this row is negative too (the row only gets
  smaller): count them all and move **up** a row.
- If it is **not negative**, everything above it in this column is not negative either (the column gets
  larger going up): move **right**.

Each step leaves a row or a column for good, so there are at most `m + n` steps.

**Related staircase searches:** 240 (search a sorted matrix), 1237, 378.

## Approaches

### 1. Start at the bottom-left; move up when you see a negative (the rest of that row is negative too), right otherwise

**Complexity.** O(m + n) time, O(1) space.

<!-- code: staircase -->

## The general form

See [problem 1237](../1237-find-positive-integer-solution-for-a-given-equation/README.md): a matrix sorted
in both directions is searched along a staircase.

- 1351 Count Negative Numbers in a Sorted Matrix.
- 240 Search a 2D Matrix II.
- 378 Kth Smallest Element in a Sorted Matrix.

## Edge cases

- All negative, or none.
- One row or one column.

## Related problems

- 240, 378.
