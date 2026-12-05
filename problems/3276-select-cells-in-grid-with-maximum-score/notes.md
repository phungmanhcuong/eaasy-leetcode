## The task

Pick cells from a grid: at most one cell per row, and all picked values different. Return the largest sum.

## Background

**Small numbers help.** There are at most 10 rows and values go up to 100.

**DP over values.** Go through the values one by one. `best[mask]` is the top score using exactly the rows in `mask`. A value can be skipped,
or taken from any free row that contains it. Each value is handled once, so no value is used twice.

## Approaches

### 1. Values are small (at most 100) and rows are few (at most 10); go through the values one by one, and keep best[mask] = most score using the rows in mask; a value can be taken from one row that has it and is still free

**Complexity.** O(100 · 2ᵐ · m).

<!-- code: values_then_rows -->

## The general form

*Matching values to few rows: bitmask DP over the rows, processing one value at a time.*

- 3276 Select Cells in Grid With Maximum Score.
- 1723 Find Minimum Time to Finish All Jobs.

## Edge cases

- Every row has the same values.

## Related problems

- 1723.
