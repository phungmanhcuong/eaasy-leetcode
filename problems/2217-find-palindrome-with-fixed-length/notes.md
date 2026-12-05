## The task

For each query `k`, return the `k`-th smallest palindrome with exactly `intLength` digits (no leading zeros), or −1 if
there are fewer than `k`.

## Background

**The first half decides everything.** A palindrome is its first half followed by the mirror image. Bigger halves give
bigger palindromes, so the `k`-th palindrome comes from the `k`-th half: `10^(half − 1) + k − 1`.

**Too big?** There are `9 · 10^(half − 1)` halves. A larger `k` has no answer.

**Odd lengths** share the middle digit: mirror the half without its last digit.

## Approaches

### 1. A palindrome of fixed length is decided by its first half, and halves come in increasing order: the k-th one is 10^(half - 1) + k - 1; mirror it (skip the middle digit for odd lengths); -1 if k is too big

**Complexity.** O(q · L).

<!-- code: kth_half -->

## The general form

See [problem 2081](../2081-sum-of-k-mirror-numbers/README.md): palindromes are counted and built from their first half.

- 2217 Find Palindrome With Fixed Length.
- 2081 Sum of k-Mirror Numbers.

## Edge cases

- `k` larger than the number of palindromes (−1).
- Length 1 (just the digits 1 to 9).

## Related problems

- 2081.
