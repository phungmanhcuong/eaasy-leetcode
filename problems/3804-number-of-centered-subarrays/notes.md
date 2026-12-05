## The task

A subarray is *centered* if its sum equals at least one of its own numbers. Count the centered subarrays.

## Background

**Small input.** With at most 500 numbers, grow every subarray from its start and keep its sum and a set of its values.

## Approaches

### 1. From each start, grow the subarray keeping its sum and the set of its values; it counts when the sum is one of those values

**Complexity.** O(n²).

<!-- code: grow_with_set -->

## The general form

*Small input: grow every subarray with running values.*

- 3804 Number of Centered Subarrays.
- 560 Subarray Sum Equals K.

## Edge cases

- Single numbers (always centered).

## Related problems

- 560.
