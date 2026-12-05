## The task

Count the subarrays in which `target` appears more than half of the time.

## Background

**Small input.** With `n ≤ 1000`, grow every subarray from its start and keep the count of `target`. For large inputs, see
[problem 3739](../3739-count-subarrays-with-majority-element-ii/README.md).

## Approaches

### 1. From each start, grow the subarray counting copies of target; it counts when target appears more than half the time

**Complexity.** O(n²).

<!-- code: grow_and_count -->

## The general form

*Small input: try every subarray with a running count.*

- 3737 Count Subarrays With Majority Element I.
- 3739 Count Subarrays With Majority Element II.

## Edge cases

- `target` not in the array (0).

## Related problems

- 3739.
