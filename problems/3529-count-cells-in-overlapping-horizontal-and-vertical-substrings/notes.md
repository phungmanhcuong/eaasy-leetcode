## The task

Read the grid two ways: row by row (left to right, then on to the next row), and column by column (top to bottom, then on to the next column). Count
the cells that are part of a match of `pattern` in both readings.

## Background

**Two long strings.** Each reading turns the grid into one string. Matches may run from the end of one row (or column) into the next.

**Find every match fast.** KMP finds all matches in linear time. A difference array then marks which positions some match covers.

**Line the two readings up.** Cell `(i, j)` is position `i · n + j` in the row reading and `j · m + i` in the column reading.

## Approaches

### 1. Read the grid row by row into one string and column by column into another; find every match of the pattern in each with KMP and mark the covered cells with a difference array; count the cells covered both ways

**Complexity.** O(m · n).

<!-- code: row_and_column_reads -->

## The general form

*"Which positions lie inside some match": find all matches (KMP or Z), then mark ranges with a difference array.*

- 3529 Count Cells in Overlapping Horizontal and Vertical Substrings.
- 28 Find the Index of the First Occurrence in a String.

## Edge cases

- Matches that wrap to the next row or column.

## Related problems

- 28.
