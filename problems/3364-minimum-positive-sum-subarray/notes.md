## The task

Among subarrays whose length is between `l` and `r`, find the smallest sum that is still above 0, or −1.

## Background

**The array is small** (at most 100 numbers), so try every start and grow up to `r` numbers.

## Approaches

### 1. The array is small: try every start and every length from l to r, and keep the smallest positive sum

**Complexity.** O(n²).

<!-- code: check_lengths -->

## The general form

*Small input: try every subarray.*

- 3364 Minimum Positive Sum Subarray.
- 209 Minimum Size Subarray Sum.

## Edge cases

- No positive sum (−1).

## Related problems

- 209.
