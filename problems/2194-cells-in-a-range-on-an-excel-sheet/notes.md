## The task

A range like `"K1:L2"` names a rectangle of spreadsheet cells. List every cell in it, column by column, and within a
column row by row.

## Background

**Two loops:** columns from the first letter to the second, rows from the first digit to the second.

## Approaches

### 1. Loop over the columns from the first letter to the second, and inside over the rows; write each cell name

**Complexity.** O(number of cells).

<!-- code: columns_then_rows -->

## The general form

*Enumerate a rectangle: two nested loops in the required order.*

- 2194 Cells in a Range on an Excel Sheet.
- 171 Excel Sheet Column Number.

## Edge cases

- A single row or a single column.

## Related problems

- 171.
