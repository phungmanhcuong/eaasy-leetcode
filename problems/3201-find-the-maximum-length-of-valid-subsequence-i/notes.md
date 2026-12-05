## The task

A subsequence is *valid* if `(sub[0] + sub[1]) % 2`, `(sub[1] + sub[2]) % 2`, … are all equal. Return the longest valid subsequence.

## Background

**Only three shapes are possible.**

- Every neighbour sum is even: all numbers have the same parity (all even, or all odd).
- Every neighbour sum is odd: the parity alternates (even, odd, even, …).

Count the evens and the odds. For the alternating shape, walk once and take a number whenever its parity differs from the last one taken.

## Approaches

### 1. The sum of neighbours is always even or always odd, so the subsequence is all even, all odd, or alternates even/odd; count the first two directly and build the longest alternating one greedily

**Complexity.** O(n).

<!-- code: parity_patterns -->

## The general form

*A rule about neighbour sums mod 2: the subsequence has only a few possible shapes.*

- 3201 Find the Maximum Length of Valid Subsequence I.
- 3202 Find the Maximum Length of Valid Subsequence II.

## Edge cases

- All numbers with the same parity.

## Related problems

- 3202.
