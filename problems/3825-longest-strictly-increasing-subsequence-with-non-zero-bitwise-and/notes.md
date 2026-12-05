## The task

Return the length of the longest strictly increasing subsequence whose bitwise AND is not 0, or 0 if there is none.

## Background

**A non-zero AND means a shared bit.** The AND of some numbers is non-zero exactly when one bit is 1 in all of them.

**One LIS per bit.** For each of the 30 bits, keep only the numbers that have it and find their longest strictly increasing subsequence with the
usual "smallest tail per length" list and binary search. The best length over all bits is the answer.

## Approaches

### 1. An AND is non-zero exactly when one bit is set in every chosen number; so for each bit, take the numbers with that bit and find their longest strictly increasing subsequence (patience sorting); the best over all bits is the answer

**Complexity.** O(30 · n log n).

<!-- code: lis_for_each_bit -->

## The general form

*A condition on the AND (or OR) of a chosen set: split the problem by bits.*

- 3825 Longest Strictly Increasing Subsequence With Non-Zero Bitwise AND.
- 300 Longest Increasing Subsequence.

## Edge cases

- Only zeros (0).

## Related problems

- 300, 2275.
