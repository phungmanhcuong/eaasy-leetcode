## The task

You may swap any two numbers, at most `k` times. Then return the largest possible subarray sum.

## Background

**Best swaps for a fixed window.** Swapping two numbers inside the window, or two outside it, does not change the window's sum. A useful swap trades a
number inside for a bigger number outside. Pair the window's smallest number with the largest outside number, the second smallest with the second
largest, and so on. Keep trading while the outside number is bigger and you have swaps left. The gains shrink with each pair, so the number of trades
that pay off can be found by binary search.

**Order statistics quickly.** Grow each window one number at a time. Keep the window's numbers in a Fenwick tree indexed by value rank, with counts and
sums. The numbers outside are "all numbers minus the window", so one more Fenwick tree of all values covers them. A walk down the tree gives the
`t`-th smallest number and the sum of the `t` smallest in O(log n).

## Approaches

### 1. For a window, the best swaps trade its smallest numbers for the largest numbers outside, one pair at a time, while the outside number is bigger (and at most k times); grow each window one number at a time, keep its numbers in a Fenwick tree over value ranks, and binary-search how many trades pay off

**Complexity.** O(n² log² n).

<!-- code: windows_with_fenwick -->

## The general form

*"Improve a window with up to k swaps": trade its smallest values for the largest values outside, with order statistics from a Fenwick tree.*

- 3962 Maximum Subarray Sum After at Most K Swaps.
- 1004 Max Consecutive Ones III.

## Edge cases

- `k = 0` (plain maximum subarray).
- The window is the whole array (nothing outside to trade with).

## Related problems

- 53, 1004.
