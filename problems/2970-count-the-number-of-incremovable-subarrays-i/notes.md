## The task

Count the non-empty subarrays whose removal leaves a strictly increasing array (an empty array counts as increasing).

## Background

**The array is tiny** (at most 50 numbers), so try removing every subarray and check the rest. For the big version, see
[problem 2972](../2972-count-the-number-of-incremovable-subarrays-ii/README.md).

## Approaches

### 1. The array is tiny, so try removing every subarray and check whether what is left is strictly increasing

**Complexity.** O(n³).

<!-- code: try_each_removal -->

## The general form

*Small input: try every subarray.*

- 2970 Count the Number of Incremovable Subarrays I.
- 2972 Count the Number of Incremovable Subarrays II.

## Edge cases

- Already increasing (every subarray works).

## Related problems

- 2972.
