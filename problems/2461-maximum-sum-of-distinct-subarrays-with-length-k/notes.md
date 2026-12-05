## The task

Among all subarrays of length `k` whose numbers are all different, return the largest sum (0 if there is none).

## Background

**A sliding window of length `k`.** Keep its sum and a count of each value. The window has all different values exactly
when the number of distinct values equals `k`.

## Approaches

### 1. Slide a window of length k, keeping its sum and a count of each value; it qualifies when it holds k different values

**Complexity.** O(n).

<!-- code: window_counts -->

## The general form

*Fixed-length windows with a "distinct" rule: a count map plus the number of distinct keys.*

- 2461 Maximum Sum of Distinct Subarrays With Length K.
- 1695 Maximum Erasure Value.

## Edge cases

- No window qualifies (0).

## Related problems

- 1695.
