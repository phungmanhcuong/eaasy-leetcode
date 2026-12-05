## The task

In a binary matrix a move toggles every bit of one row or one column. Each row is read as a binary number.
After any number of moves, return the largest possible **sum of the rows**.

## Background

**Three structural facts.**

1. **Order does not matter and doing a move twice cancels.** A solution is just a set of rows and a set of
   columns to flip.
2. **The leading bit dominates.** The first column is worth `2^(n−1)` per row: more than all the remaining bits
   of that row together (`2^(n−1) − 1`). So in an optimal solution **every row starts with 1**.
3. **Given the row flips, columns are independent.** Each further column contributes
   `(number of ones in it) · 2^(n−1−c)`; flipping it turns `k` ones into `m − k`. Take the larger.

**Greedy.** Make the first column all ones by flipping the rows that start with 0 (the alternative, flipping
the first column and the complementary rows, gives the same matrix). Then, for every other column, count the
ones **after** the row flips and keep `max(ones, m − ones)`.

No flipping needs to be carried out: a row was flipped exactly when its first bit was 0, so the bit seen in
column `c` is 1 iff `grid[r][c] == grid[r][0]`.

**Why this is optimal and not just plausible.** Fact 2 is an exchange argument on the most significant
position; after it, the row flips are forced (up to the global symmetry), and fact 3 solves the rest exactly.
The exhaustive version (all `2^m` row subsets, columns chosen greedily for each) confirms it on small inputs.

**Pattern: lexicographic / most-significant-first greedy.** When positions have weights that dominate
everything after them (binary digits, decimal digits, lexicographic order), decide the most significant
position first: 402, 670, 1323, 2311.

## Approaches

### 1. Flip rows so that the first column is all ones; then flip every column that has more zeros than ones

**Complexity.** O(m·n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: greedy_first_column_then_columns -->

### 2. Try every subset of row flips; for each, choose the column flips greedily

**Complexity.** O(2ᵐ · m · n) (marked slow); the check of the greedy.

<!-- code: try_all_row_flips -->

## The general form

See [problem 782](../0782-transform-to-chessboard/README.md): whole-row / whole-column operations.

- 861 Score After Flipping Matrix (maximise the binary value).
- 1072 Flip Columns For Maximum Number of Equal Rows.
- 2128 Remove All Ones With Row and Column Flips.
- 1284 Minimum Number of Flips to Convert Binary Matrix to Zero Matrix (cell-centred flips: subsets).
- 670 Maximum Swap, 402 Remove K Digits (most significant position first).

## Edge cases

- A single row (all ones is reachable) or a single column.
- A column with as many zeros as ones (flipping changes nothing).
- All zeros or all ones.

## Related problems

- 1072, 2128 Remove All Ones With Row and Column Flips, 782 Transform to Chessboard.
