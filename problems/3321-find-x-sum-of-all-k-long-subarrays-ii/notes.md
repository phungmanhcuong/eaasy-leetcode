## The task

Same as [problem 3318](../3318-find-x-sum-of-all-k-long-subarrays-i/README.md), with up to 10⁵ numbers: the x-sum of every window of length
`k`.

## Background

**Keep the ranking up to date.** Each value in the window is a pair (count, value). Split the pairs into two sorted sets:

- **top**: the `x` best pairs (highest count, then bigger value), with their total `count × value`;
- **rest**: all other pairs.

**When the window moves,** one value enters and one leaves, so two counts change. For each: take its old pair out, put the new pair into
**rest**, then move pairs between the sets until **top** again holds the `x` best. The answer for the window is the total of **top**.

## Approaches

### 1. Keep the window's (count, value) pairs split into two sorted sets: the top x and the rest, with the sum of the top; when a count changes, take the pair out, put the new one in, and move pairs between the sets until the top again holds the x best

**Complexity.** O(n log n).

<!-- code: top_and_rest -->

## The general form

*"Sum of the top x" in a sliding window: two sorted sets (top and rest) with a running sum.*

- 3321 Find X-Sum of All K-Long Subarrays II.
- 480 Sliding Window Median.

## Edge cases

- Fewer than `x` different values in a window.

## Related problems

- 3318, 480.
