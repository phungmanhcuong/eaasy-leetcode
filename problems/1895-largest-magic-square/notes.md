## The task

A *magic square* is a `k × k` block where every row, every column and both diagonals have the same sum. Return the
largest `k` for any block in the grid (a single cell always counts).

## Background

**Try sizes from the largest down**; the first size with a magic block is the answer.

**Prefix sums make each row and column sum O(1)**: one prefix array per row and one per column. The two diagonals
are just added up directly.

**Size.** The grid is at most 50 × 50: fast enough.

## Approaches

### 1. Try square sizes from the largest down; for each position check every row, column and both diagonals have the same sum, using row and column prefix sums

**Complexity.** O(m · n · min(m, n)²).

<!-- code: largest_first -->

## The general form

*Search for the largest valid block: try sizes from large to small; prefix sums make the checks cheap.*

- 1895 Largest Magic Square.
- 840 Magic Squares In Grid.
- 1878 Get Biggest Three Rhombus Sums in a Grid.

## Edge cases

- No block larger than 1.

## Related problems

- 840, 1878.
