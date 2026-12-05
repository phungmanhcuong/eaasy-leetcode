## The task

Return the largest absolute value of the sum of any subarray (it may be empty).

## Background

**A subarray sum is the difference of two prefix sums.** So the largest `|sum|` is the largest gap between any
two prefix sums: the largest prefix minus the smallest one (including the empty prefix, 0). The order does not
matter because we take the absolute value.

(Equivalently: run Kadane's algorithm twice, once for the biggest sum and once for the most negative.)

## Approaches

### 1. A subarray sum is the difference of two prefix sums, so the largest absolute sum is (largest prefix sum) - (smallest prefix sum), counting the empty prefix 0

**Complexity.** O(n) time, O(1) space.

<!-- code: prefix_range -->

## The general form

*Extreme subarray sums: compare prefix sums.*

- 1749 Maximum Absolute Sum of Any Subarray.
- 53 Maximum Subarray.

## Edge cases

- All negative numbers.

## Related problems

- 53.
