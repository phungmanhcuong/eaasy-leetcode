## The task

Replace each element by its **rank**: 1 for the smallest value, 2 for the next larger value, and so on.
Equal values get the same rank.

## Background

**Sort the distinct values and number them.** The position of a value in the sorted list of distinct
values (starting at 1) is its rank. A hash map from value to rank then rewrites the array.

**This is called coordinate compression.** It replaces big or spread-out numbers by small consecutive
numbers while keeping their order. It is often a first step before using an array or a Fenwick tree indexed
by value (315, 493, 1157).

**Related:** 1366 (rank teams), 1365, 315.

## Approaches

### 1. Sort the distinct values, number them 1, 2, 3, ..., and replace each element by its number

**Complexity.** O(n log n) time, O(n) space.

<!-- code: sorted_distinct_ranks -->

## The general form

*Coordinate compression: values → their positions among the sorted distinct values.*

- 1331 Rank Transform of an Array.
- 1632 Rank Transform of a Matrix.
- 315 Count of Smaller Numbers After Self.

## Edge cases

- An empty array.
- All values equal (all rank 1).
- Negative values.

## Related problems

- 1632, 315.
