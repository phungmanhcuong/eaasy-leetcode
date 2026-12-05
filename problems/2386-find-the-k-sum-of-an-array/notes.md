## The task

Return the `k`-th largest sum among all subsequences of `nums` (the empty subsequence has sum 0; equal sums count
separately).

## Background

**The largest sum** takes every positive number. Every other subsequence differs from it by some changes, and each change
**costs** `|x|`: leaving out a positive `x`, or taking a negative `x`. So the `k`-th largest sum is
`best − (the k-th smallest total cost)`, where a "total cost" is the sum of any subset of the `|x|` values.

**The k-th smallest subset sum.** Sort the costs. Use a heap of subsets described by (sum, index of their largest chosen
cost). From a subset ending at `i`, make two new ones: also take `cost[i + 1]`, or replace `cost[i]` with `cost[i + 1]`.
This produces every subset exactly once, in increasing order of sum. The empty set (sum 0) is the 1st; pop `k − 1` times.

## Approaches

### 1. The largest sum takes every positive number; every other subsequence is that sum minus a 'loss' (dropping a positive or adding a negative costs its absolute value); the k-th largest sum = best minus the k-th smallest subset sum of the absolute values, found with a heap

**Complexity.** O(n log n + k log k).

<!-- code: best_minus_kth_loss -->

## The general form

*k-th best subset sum: turn it into "k-th smallest loss" and grow subsets with a heap (take next / swap last for next).*

- 2386 Find the K-Sum of an Array.
- 373 Find K Pairs with Smallest Sums.

## Edge cases

- `k = 1` (the best sum).
- All numbers negative.

## Related problems

- 373.
