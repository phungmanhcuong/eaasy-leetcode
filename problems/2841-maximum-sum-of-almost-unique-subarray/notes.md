## The task

Among all subarrays of length `k` that have at least `m` different values, return the largest sum (or 0 if there are none).

## Background

**Slide a window of length `k`.** Each step adds one value on the right and removes one on the left. Keep:

- the window's sum,
- a count of each value, so the number of different values is the number of keys.

## Approaches

### 1. Slide a window of length k; keep its sum and the count of each value (so we know how many different values it has); keep the best sum among windows with at least m different values

**Complexity.** O(n).

<!-- code: window_counts -->

## The general form

*Fixed-length windows with a "different values" condition: a sliding window with a count map.*

- 2841 Maximum Sum of Almost Unique Subarray.
- 2461 Maximum Sum of Distinct Subarrays With Length K.

## Edge cases

- No window qualifies (0).

## Related problems

- 2461.
