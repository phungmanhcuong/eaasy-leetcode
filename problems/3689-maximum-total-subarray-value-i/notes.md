## The task

Choose exactly `k` subarrays (the same subarray may be chosen more than once). A subarray's value is its largest minus its smallest number. Return the
largest total value.

## Background

**The whole array is the best subarray.** It contains the overall max and min, so its value is the largest possible. Choosing it `k` times is allowed.
For `k` different subarrays, see [problem 3691](../3691-maximum-total-subarray-value-ii/README.md).

## Approaches

### 1. Subarrays may repeat, and the whole array has the largest (max - min) of all; so pick it k times

**Complexity.** O(n).

<!-- code: whole_array_k_times -->

## The general form

*When choices may repeat, take the single best choice every time.*

- 3689 Maximum Total Subarray Value I.
- 3691 Maximum Total Subarray Value II.

## Edge cases

- All numbers equal (0).

## Related problems

- 3691.
