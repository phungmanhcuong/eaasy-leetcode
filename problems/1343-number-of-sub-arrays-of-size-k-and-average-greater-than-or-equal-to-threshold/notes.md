## The task

Count the subarrays of length exactly `k` whose average is at least `threshold`.

## Background

**Average ≥ threshold is the same as sum ≥ k · threshold.** Comparing sums avoids division and rounding.

**Fixed-size sliding window.** Keep the sum of the current `k` elements. Moving one step adds the new element
and removes the one that dropped out. Each step is O(1).

**Related:** 643 (maximum average of a window), 1052, 1456 (most vowels in a window).

## Approaches

### 1. Slide a window of size k, keeping its sum; count windows whose sum is at least k * threshold

**Complexity.** O(n) time, O(1) space.

<!-- code: window_sum -->

## The general form

*Windows of a fixed length: add the new element, remove the old one.*

- 1343 Number of Sub-arrays of Size K and Average ≥ Threshold.
- 643 Maximum Average Subarray I.
- 1456 Maximum Number of Vowels in a Substring of Given Length.

## Edge cases

- `k = 1`.
- `k` equal to the array length.
- No window qualifies.

## Related problems

- 643, 1456.
