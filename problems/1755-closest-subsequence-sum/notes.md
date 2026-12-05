## The task

Choose a subsequence (any subset, possibly empty) of up to 40 numbers so that its sum is as close as possible
to `goal`. Return the smallest `|sum − goal|`.

## Background

**2⁴⁰ subsets are far too many.** But 2²⁰ ≈ 1 million is fine.

**Meet in the middle.** Split the numbers into two halves of 20. List every subset sum of each half. Any subset
of all the numbers is one subset from each half, so its sum is `a + b`. For each `a` from the left list, the
best `b` is the one closest to `goal − a`: sort the right list and binary search.

**Building all subset sums quickly:** start from `[0]`; for each number, add it to every sum so far.

**Related:** 2035 (partition into two arrays with minimum difference), 1982, 805.

## Approaches

### 1. Split the numbers into two halves; list all subset sums of each half (2^20 each); sort one list, and for every sum of the other find the closest partner by binary search

**Complexity.** O(2^(n/2) · n) time, O(2^(n/2)) space.

<!-- code: split_halves -->

## The general form

*Too many subsets, but half as many is fine: meet in the middle.*

- 1755 Closest Subsequence Sum.
- 2035 Partition Array Into Two Arrays to Minimize Sum Difference.
- 805 Split Array With Same Average.

## Edge cases

- The empty subset is best (sum 0).
- Negative numbers.

## Related problems

- 2035, 805.
