## The task

A subsequence with indexes `i₀ < i₁ < …` is *balanced* if `nums[iⱼ] − nums[iⱼ₋₁] ≥ iⱼ − iⱼ₋₁` for every step. Return the largest
sum of a balanced subsequence.

## Background

**Rewrite the rule.** `nums[j] − nums[i] ≥ j − i` is the same as `nums[i] − i ≤ nums[j] − j`. So give each index the key
`nums[i] − i`. A balanced subsequence is one whose keys never go down.

**DP.** `best[j] = nums[j] + (the best sum of an earlier subsequence whose last key is at most key[j])`, or just `nums[j]` if that
earlier sum is negative.

**Fast lookups.** "Best value among keys up to some limit" is a prefix maximum. Sort the keys, give each a rank, and use a Fenwick
tree that stores maximums.

## Approaches

### 1. The rule nums[j] - nums[i] >= j - i means nums[i] - i <= nums[j] - j, so the keys nums[i] - i must not go down; best[j] = nums[j] + the best earlier sum with a key at most nums[j] - j; a Fenwick tree for prefix maximum over the sorted keys gives that fast

**Complexity.** O(n log n).

<!-- code: fenwick_max -->

## The general form

*Best subsequence whose keys never go down: DP plus a Fenwick tree (or segment tree) for prefix maximums.*

- 2926 Maximum Balanced Subsequence Sum.
- 1626 Best Team With No Conflicts.

## Edge cases

- All numbers negative (the answer is the largest single number).

## Related problems

- 1626.
