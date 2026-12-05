## The task

Same values as [problem 3689](../3689-maximum-total-subarray-value-i/README.md) (a subarray is worth its max minus its min), but now the `k` chosen
subarrays must all be different. Return the largest total.

## Background

**Shorter is never better.** Removing a number from either end can only lower the max or raise the min, so the value never grows.

**Best-first search.** Every subarray can be reached from the whole array by removing ends one at a time, and each step never increases the value.
So start with the whole array in a max-heap. Each time, take the best subarray and push its two neighbours (without the first or without the last
number), skipping ones already pushed. The first `k` taken are the `k` best.

**Fast values.** Sparse tables give the max and min of any range in O(1).

## Approaches

### 1. A subarray's value (max - min) never grows when it gets shorter; so start from the whole array in a max-heap, and each time take the best subarray and push its two shorter neighbours (drop the first or the last number), skipping ones already seen; a sparse table gives range max and min

**Complexity.** O(n log n + k log k).

<!-- code: shrink_from_the_best -->

## The general form

*Top `k` items when every item can be reached from the best one by steps that never improve it: best-first search with a heap and a "seen" set.*

- 3691 Maximum Total Subarray Value II.
- 373 Find K Pairs with Smallest Sums.

## Edge cases

- `k` equal to the number of subarrays.

## Related problems

- 3689, 373.
