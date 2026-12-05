## The task

Equal-length strings are written one per row. Delete every **column** that is not sorted (non-decreasing)
from top to bottom; return how many columns are deleted.

## Background

**Each column is judged on its own.** A column is sorted exactly when no character is larger than the one
below it; one violation suffices. Count the columns with a violation.

**Reading a matrix by columns.** Outer loop over the column index, inner loop over rows; in Python
`zip(*strs)` transposes the list of strings.

**The series.**

| Problem | Requirement after deleting columns | Method |
|---|---|---|
| 944 | every remaining **column** sorted | independent check per column |
| 955 | the **rows** in lexicographic order | greedy left to right, remembering which neighbouring rows are already strictly ordered |
| 960 | every **row** sorted | longest "common increasing" subsequence of columns (LIS-style DP) |

## Approaches

### 1. For each column compare vertically adjacent characters; count the columns with a descent

**Complexity.** O(rows · columns) time, O(1) space.

<!-- code: check_each_column -->

## The general form

*Column-wise scans of a grid of characters:*

- 944 Delete Columns to Make Sorted.
- 955 Delete Columns to Make Sorted II, 960 Delete Columns to Make Sorted III.
- 14 Longest Common Prefix (column by column until a mismatch).
- 6 Zigzag Conversion, 48 Rotate Image (index mapping).

## Edge cases

- One row (every column is sorted).
- Equal characters (sorted).
- Every column unsorted.

## Related problems

- 955 Delete Columns to Make Sorted II, 960 Delete Columns to Make Sorted III, 14.
