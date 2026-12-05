## The task

Flip as few cells as possible so that **either** every row is a palindrome **or** every column is a palindrome.

## Background

**Mirror pairs.** A row is a palindrome when each cell equals its mirror cell. Each mismatched pair needs one flip. Add this up over all rows,
and separately over all columns, and take the cheaper choice.

## Approaches

### 1. Making a row a palindrome costs one flip per mismatched mirror pair; add that up for all rows, and separately for all columns, and take the cheaper

**Complexity.** O(m · n).

<!-- code: rows_or_columns -->

## The general form

*Palindrome fixes: one change per mismatched mirror pair.*

- 3239 Minimum Number of Flips to Make Binary Grid Palindromic I.
- 3240 Minimum Number of Flips to Make Binary Grid Palindromic II.

## Edge cases

- One row or one column.

## Related problems

- 3240.
