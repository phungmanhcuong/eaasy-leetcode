## The task

Remove as few numbers as possible so the rest forms a *mountain*: strictly increasing up to a peak, then
strictly decreasing, with at least one number on each side of the peak.

## Background

**Choose the peak, then keep as much as possible on each side.** For a peak at index `i`:

- the most numbers we can keep on the left is the **longest increasing subsequence ending at `i`**;
- the most on the right is the **longest decreasing subsequence starting at `i`**.

So for each `i`, the mountain keeps `up[i] + down[i] − 1` numbers (the peak is counted twice). Both sides must
have more than just the peak.

**Size.** With up to 1,000 numbers, the O(n²) longest-increasing-subsequence DP from both directions is fine.
The O(n log n) version from [problem 300](../0300-longest-increasing-subsequence/README.md) also works.

## Approaches

### 1. For each index compute the longest increasing run ending there (from the left) and the longest decreasing run starting there (to the right); the best peak keeps up + down - 1 numbers

**Complexity.** O(n²) time, O(n) space.

<!-- code: up_and_down_lengths -->

## The general form

*Best "up then down" shape: longest increasing subsequence from both ends, combined at each middle point.*

- 1671 Minimum Number of Removals to Make Mountain Array.
- 300 Longest Increasing Subsequence.
- 845 Longest Mountain in Array.

## Edge cases

- Already a mountain (0).
- Equal neighbours at the top (one must go).

## Related problems

- 300, 845.
