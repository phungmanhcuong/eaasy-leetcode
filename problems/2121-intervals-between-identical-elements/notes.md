## The task

For each index `i`, add up the distances `|i − j|` to every other index `j` with the same value.

## Background

**Work value by value.** Collect the indexes of each value (they come out sorted).

**Distances in one pass with sums.** For the `k`-th index `i` of a group:

- the `k` indexes to its left are all smaller, so their distances add up to `k · i − (their sum)`;
- the indexes to its right are all bigger, so their distances add up to `(their sum) − (their count) · i`.

Keep a running sum of the left part; the right part is the group total minus that.

## Approaches

### 1. Group the indexes of each value; within a group, going left to right, the distance to all earlier indexes is count * i - their sum, and to all later ones their sum - count * i

**Complexity.** O(n).

<!-- code: group_prefix_sums -->

## The general form

See [problem 1685](../1685-sum-of-absolute-differences-in-a-sorted-array/README.md): sums of distances to sorted
points from prefix sums.

- 2121 Intervals Between Identical Elements.
- 1685 Sum of Absolute Differences in a Sorted Array.

## Edge cases

- Values that appear once (0).
- Large sums (64 bits).

## Related problems

- 1685.
