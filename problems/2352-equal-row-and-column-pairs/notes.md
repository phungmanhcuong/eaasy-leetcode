## The task

Count the pairs (row `r`, column `c`) where row `r` and column `c` hold the same numbers in the same order.

## Background

**Rows become keys.** Count each row as a tuple. Then for each column, look up how many rows equal it.

## Approaches

### 1. Count each row (as a tuple); for each column, add how many rows equal it

**Complexity.** O(n²).

<!-- code: row_counts -->

## The general form

*Match whole rows and columns: turn them into hashable keys and count.*

- 2352 Equal Row and Column Pairs.
- 49 Group Anagrams.

## Edge cases

- Duplicate rows (each counts).

## Related problems

- 49.
