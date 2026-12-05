## The task

An `n × n` matrix is valid if every row and every column contains all numbers from 1 to `n`. Check it.

## Background

**No repeats means nothing missing.** A row has `n` numbers, all between 1 and `n`. So it contains all of them exactly
when none repeats. Check each row and each column with a set.

## Approaches

### 1. Every row and every column must contain n different values from 1 to n

**Complexity.** O(n²).

<!-- code: row_and_column_sets -->

## The general form

See [problem 36](../0036-valid-sudoku/README.md): check groups of a grid for repeats with sets.

- 2133 Check if Every Row and Column Contains All Numbers.
- 36 Valid Sudoku.

## Edge cases

- Valid rows but repeated columns.

## Related problems

- 36.
