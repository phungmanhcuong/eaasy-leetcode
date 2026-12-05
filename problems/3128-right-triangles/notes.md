## The task

Count the triples of cells with value 1 where one cell shares a row with the second and a column with the third (a "right triangle").

## Background

**Count by the corner.** The corner is the cell that shares a row with one point and a column with the other. For a corner 1, choose any
other 1 in its row and any other 1 in its column. So it gives `(ones in row − 1) × (ones in column − 1)` triangles.

## Approaches

### 1. A right triangle has its corner at a 1; the other two points are another 1 in the same row and another 1 in the same column; count the 1s in each row and column and multiply

**Complexity.** O(m · n).

<!-- code: corner_counts -->

## The general form

*Count shapes by a special point: fix that point and multiply the choices.*

- 3128 Right Triangles.
- 1072 Flip Columns For Maximum Number of Equal Rows.

## Edge cases

- No two 1s in any row (0).

## Related problems

- 1072.
