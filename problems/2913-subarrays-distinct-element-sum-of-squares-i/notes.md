## The task

For every subarray, count its different values and square that count. Return the sum over all subarrays.

## Background

**The array is tiny** (at most 100 numbers). Fix the start, grow the end one step at a time, and keep a set of the values seen.
For the big version, see [problem 2916](../2916-subarrays-distinct-element-sum-of-squares-ii/README.md).

## Approaches

### 1. Fix the start, grow the subarray to the right, and keep a set of its values; add the square of the set size for each end

**Complexity.** O(n²).

<!-- code: extend_right -->

## The general form

*Sum something over all subarrays: fix the start and update as the end moves.*

- 2913 Subarrays Distinct Element Sum of Squares I.
- 2916 Subarrays Distinct Element Sum of Squares II.

## Edge cases

- All values equal.

## Related problems

- 2916.
