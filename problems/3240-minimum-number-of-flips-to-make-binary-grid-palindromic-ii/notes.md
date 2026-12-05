## The task

Flip as few cells as possible so that **every** row and **every** column is a palindrome, and the total number of 1s is a multiple of 4.

## Background

**Cells come in mirror groups.**

- **Groups of 4** (a cell and its mirrors across both middles): all four must be equal. Make them all 0 or all 1, whichever is cheaper.
  Either way they add 0 or 4 ones, so the multiple of 4 is not affected.
- **Pairs** on the middle row or middle column (odd sizes): both cells must be equal. Each pair adds 0 or 2 ones.
- **The centre cell** (both sizes odd): it would add a single 1, so it must be 0.

**The multiple of 4 is decided by the pairs.** Each pair of 1s adds 2. A mismatched pair costs 1 flip and can become `00` or `11`, whichever
we need. If the number of `11` pairs is odd, one mismatched pair can become `11` for free. If there is no mismatched pair, one `11` pair must
be broken: 2 flips.

## Approaches

### 1. Cells fall into groups of 4 mirror cells (fix each to all 0s or all 1s, whichever is cheaper), mirror pairs on the middle row or column, and possibly the centre cell (must be 0); the pairs then decide whether the number of 1s can be made a multiple of 4

**Complexity.** O(m · n).

<!-- code: groups_and_middle -->

## The general form

*Symmetry in two directions: split cells into groups of 4, pairs on the middle lines, and the centre.*

- 3240 Minimum Number of Flips to Make Binary Grid Palindromic II.
- 3239 Minimum Number of Flips to Make Binary Grid Palindromic I.

## Edge cases

- A single row or column of 1s.

## Related problems

- 3239.
