## The task

The array is *K-increasing* if `arr[i − k] ≤ arr[i]` for every valid `i`. One operation changes any number to any
value. Return the fewest operations.

## Background

**The rule only links positions `k` apart.** So the array falls apart into `k` separate chains: positions
`s, s + k, s + 2k, …`. Each chain must become non-decreasing, and the chains do not affect each other.

**One chain:** keep its longest non-decreasing subsequence and change everything else (changed values can always be
made to fit). The longest such subsequence is found with the "smallest tails" binary search from
[problem 300](../0300-longest-increasing-subsequence/README.md), using `bisect_right` so that equal values may repeat.

## Approaches

### 1. The rule only links positions k apart, so split the array into k chains; in each chain keep its longest non-decreasing subsequence and change the rest

**Complexity.** O(n log n).

<!-- code: lis_per_chain -->

## The general form

See [problem 300](../0300-longest-increasing-subsequence/README.md): fewest changes to make something sorted = length
minus the longest sorted subsequence.

- 2111 Minimum Operations to Make the Array K-Increasing.
- 300 Longest Increasing Subsequence.
- 1671 Minimum Number of Removals to Make Mountain Array.

## Edge cases

- `k = 1` (the whole array is one chain).
- Equal values.

## Related problems

- 300, 1671.
