## The task

For each index `i`, take the subarray from `max(0, i − nums[i])` to `i`. Return the sum of all these subarray sums.

## Background

**Prefix sums** give each subarray sum with one subtraction.

## Approaches

### 1. For each index i, add the sum of nums[max(0, i - nums[i]) .. i], read from prefix sums

**Complexity.** O(n).

<!-- code: prefix_sums -->

## The general form

*Many subarray sums: prefix sums.*

- 3427 Sum of Variable Length Subarrays.
- 303 Range Sum Query - Immutable.

## Edge cases

- A value larger than its index (the subarray starts at 0).

## Related problems

- 303.
