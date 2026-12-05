## The task

In an `n × n` binary matrix one move swaps two rows or two columns. Return the minimum number of moves to turn
the matrix into a chessboard (no two orthogonally adjacent cells equal), or −1 if it is impossible.

## Background

No search: the solution is a chain of observations about what swaps can and cannot change.

**1. Swaps preserve the relation between lines.** Swapping columns permutes the entries of every row in the
same way; swapping rows moves whole rows. In a chessboard there are only **two kinds of rows**, a pattern and
its complement, and likewise for columns. Since swaps cannot create this property, the input must already have
it: *every row equals the first row or its complement*. Equivalent compact test: for all `r, c`

```text
board[0][0] ^ board[r][0] ^ board[0][c] ^ board[r][c] == 0
```

**2. Balance.** A chessboard row has ⌊n/2⌋ or ⌈n/2⌉ ones, and the two kinds of rows appear ⌊n/2⌋ / ⌈n/2⌉
times. Given property 1 it suffices to check the **first row** (number of ones) and the **first column**.

**3. Rows and columns are independent problems.** Column swaps bring the first row to an alternating pattern
(which, by property 1, fixes every row's column order at once); row swaps bring the first column to an
alternating pattern. The total is the sum of the two.

**4. Counting swaps for one line.** Compare the line with the target `0 1 0 1 …`: let `d` positions differ.
One swap of two misplaced, opposite entries repairs two positions, so `d / 2` swaps are needed, and `d` must be
even. The other target `1 0 1 0 …` has `n − d` differences.

- `n` even: both targets are possible: use `min(d, n − d)`.
- `n` odd: only one target has the right number of ones; it is the one whose difference count is **even**.

```text
answer = (rowSwapsCount + colSwapsCount) / 2          (counts of misplaced lines, as chosen above)
```

**Method.** *Find the invariants of the moves, reduce to independent one-dimensional problems, count
mismatches.* The same line of attack solves 1247, 1536 and 2128.

## Approaches

### 1. Check the structural invariants, then count misplaced rows and columns; half of each is the number of swaps

**Complexity.** O(n²) time for the validation, O(1) extra space.

<!-- code: validate_then_count_swaps -->

## The general form

*Matrix transformations by whole-row / whole-column operations: reason about rows and columns separately.*

- 782 Transform to Chessboard (swaps).
- 1536 Minimum Swaps to Arrange a Binary Grid (adjacent row swaps; trailing zeros per row).
- 2128 Remove All Ones With Row and Column Flips (rows equal or complementary: the same invariant).
- 1072 Flip Columns For Maximum Number of Equal Rows (rows grouped by pattern up to complement).
- 861 Score After Flipping Matrix.

## Edge cases

- Already a chessboard (0); a 1 × 1 board.
- Balanced counts but rows that are neither equal nor complementary (−1).
- Unbalanced first row or column (−1).
- Odd `n` (the target pattern is forced), even `n` (choose the cheaper).

## Related problems

- 1536, 2128 Remove All Ones With Row and Column Flips, 1072, 861.
