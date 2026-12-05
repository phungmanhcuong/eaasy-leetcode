## The task

A subarray is *complete* if it has as many distinct values as the whole array. Count the complete subarrays.

## Background

**Sliding window, counting starts.** For a fixed right end, if a start works then every earlier start works too. Move the
left end forward while the window is still complete. After that, the starts `0 … left − 1` are exactly the ones that work,
so add `left`.

## Approaches

### 1. For each right end, shrink the left end while the window still has every distinct value; then every start before the left end gives a complete subarray

**Complexity.** O(n).

<!-- code: shrink_window -->

## The general form

*Count subarrays that contain "enough": shrink while still enough, then add the number of earlier starts.*

- 2799 Count Complete Subarrays in an Array.
- 1358 Number of Substrings Containing All Three Characters.

## Edge cases

- All numbers equal (every subarray).

## Related problems

- 1358.
