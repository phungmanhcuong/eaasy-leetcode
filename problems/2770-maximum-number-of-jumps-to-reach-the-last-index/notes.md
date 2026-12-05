## The task

Start at index 0. You may jump forward from `i` to `j` when `|nums[j] − nums[i]| ≤ target`. Return the **most** jumps that
reach the last index, or −1.

## Background

**DP from left to right.** Jumps only go forward, so `most[j]` depends only on earlier indexes: the best `most[i] + 1` over
every reachable `i` with a small enough difference.

## Approaches

### 1. most[j] = most jumps to reach j; for every earlier reachable i with |nums[j] - nums[i]| <= target, most[j] = max(most[j], most[i] + 1)

**Complexity.** O(n²).

<!-- code: jump_dp -->

## The general form

*Longest path in a forward-only graph: DP in index order.*

- 2770 Maximum Number of Jumps to Reach the Last Index.
- 300 Longest Increasing Subsequence.

## Edge cases

- The last index cannot be reached (−1).

## Related problems

- 300.
