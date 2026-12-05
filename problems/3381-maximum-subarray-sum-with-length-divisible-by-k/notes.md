## The task

Return the largest sum of a subarray whose length is divisible by `k`.

## Background

**Prefix sums, grouped by position mod `k`.** The subarray between prefix positions `i` and `j` has length `j − i`, which is a multiple of `k`
exactly when `i` and `j` have the same remainder mod `k`. For each `j`, the best start is the smallest prefix sum seen at a position with the
same remainder.

## Approaches

### 1. A subarray from i to j has a length divisible by k exactly when the prefix indexes i and j + 1 have the same remainder mod k; keep the smallest prefix sum seen for each remainder and subtract it

**Complexity.** O(n).

<!-- code: min_prefix_by_remainder -->

## The general form

*Subarrays with a length rule: prefix sums, keeping the best start per remainder of the position.*

- 3381 Maximum Subarray Sum With Length Divisible by K.
- 974 Subarray Sums Divisible by K.

## Edge cases

- All numbers negative.

## Related problems

- 974.
