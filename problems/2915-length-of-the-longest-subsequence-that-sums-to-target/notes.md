## The task

Return the length of the longest subsequence whose numbers add up to exactly `target`, or −1.

## Background

**A knapsack that counts items.** Order does not matter for a sum, so this is "pick a subset". `most[s]` is the most numbers
that add up to exactly `s`. Each number can be used once, so go through the sums from high to low when adding it.

## Approaches

### 1. most[s] = the most numbers that add up to exactly s; each number is used at most once, so update sums from high to low

**Complexity.** O(n · target).

<!-- code: knapsack_length -->

## The general form

*Subset with an exact sum, best by count: 0/1 knapsack.*

- 2915 Length of the Longest Subsequence That Sums to Target.
- 416 Partition Equal Subset Sum.

## Edge cases

- No subset reaches the target (−1).

## Related problems

- 416.
