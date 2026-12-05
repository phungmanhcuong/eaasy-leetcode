## The task

Every second, each `nums1[i]` grows by `nums2[i]`. Then you may reset one `nums1[i]` to 0. Return the fewest seconds until the
sum of `nums1` is at most `x`, or −1.

## Background

**Never reset an index twice.** A second reset of the same index wastes a move. So after `t` seconds, at most `t` different
indexes were reset, each once.

**What a reset saves.** Resetting index `i` at second `j` removes `nums1[i] + j · nums2[i]` from the total. Later seconds remove
more, so the faster-growing indexes should be reset later.

**Sort, then a knapsack.** Sort by `nums2`. Then choosing which `j` indexes to reset is a knapsack: the k-th chosen index (in
sorted order) is reset at second k. `saved[j]` is the most we can remove with `j` resets.

**Find `t`.** Without resets, the sum after `t` seconds is `sum1 + t · sum2`. Return the first `t` where
`sum1 + t · sum2 − saved[t] ≤ x`. More than `n` seconds never helps.

## Approaches

### 1. Each index is reset at most once, and the ones reset later should be the ones that grow faster; sort by growth, then dp[j] = most total saved by resetting j indexes; try t = 0..n and return the first t that brings the sum to x or less

**Complexity.** O(n²).

<!-- code: sorted_dp -->

## The general form

*Choose items and an order, where later items are worth more: sort by the growth rate, then a knapsack on how many.*

- 2809 Minimum Time to Make Array Sum At Most x.
- 1402 Reducing Dishes.

## Edge cases

- Already small enough (0).
- Impossible (−1).

## Related problems

- 1402.
