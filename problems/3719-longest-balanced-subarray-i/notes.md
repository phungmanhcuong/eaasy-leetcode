## The task

A subarray is *balanced* if it has as many different even values as different odd values. Return the length of the longest balanced subarray.

## Background

**Try every subarray.** With `n ≤ 1500`, grow each subarray from its start and keep two sets: the different evens and the different odds. For large
arrays, see [problem 3721](../3721-longest-balanced-subarray-ii/README.md).

## Approaches

### 1. From each start, grow the subarray keeping the sets of different even and different odd values; it is balanced when both sets have the same size

**Complexity.** O(n²).

<!-- code: grow_with_sets -->

## The general form

*Small input with a "distinct counts" rule: grow every subarray with sets.*

- 3719 Longest Balanced Subarray I.
- 3721 Longest Balanced Subarray II.

## Edge cases

- No balanced subarray (0).

## Related problems

- 3721.
