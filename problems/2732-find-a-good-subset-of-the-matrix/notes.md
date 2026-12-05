## The task

The grid has at most 5 columns. Choose a non-empty set of rows such that, in every column, the 1s among the chosen rows
are at most half the number of chosen rows (rounded down). Return the sorted row indexes, or `[]`.

## Background

**One or two rows are always enough.** A single row works only if it is all zeros. Two rows work if they never have a 1 in
the same column. It can be shown that if any good set exists, one of these small ones does too.

**Few column patterns.** With at most 5 columns, a row is one of 32 masks. Remember the first row for each mask, then check
every pair of masks.

**Checking.** Any good set is accepted.

## Approaches

### 1. With at most 5 columns, a good subset exists exactly when there is an all-zero row or two rows with no 1 in the same column; remember the first row for each of the 32 masks and check pairs of masks

**Complexity.** O(m · n + 32²).

<!-- code: one_or_two_rows -->

## The general form

*Few columns: rows become small bitmasks; check pairs of masks instead of pairs of rows.*

- 2732 Find a Good Subset of the Matrix.
- 2506 Count Pairs Of Similar Strings.

## Edge cases

- A row of zeros.
- No good set (empty list).

## Related problems

- 2506.
