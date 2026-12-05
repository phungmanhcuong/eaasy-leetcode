## The task

`nums` is sorted. For every element, return the sum of its distances to all other elements.

## Background

**Sorted means no absolute values are needed.** For element `x` at index `i`:

- the `i` numbers to its left are all `≤ x`: their distances add up to `i · x − (sum of the left part)`;
- the `n − 1 − i` numbers to its right are all `≥ x`: their distances add up to
  `(sum of the right part) − (n − 1 − i) · x`.

A running sum gives the left part; total minus left minus `x` gives the right part. O(n) instead of O(n²).

## Approaches

### 1. In sorted order, numbers to the left are smaller and to the right larger; with prefix sums, the distance sum at i is (i * x - left sum) + (right sum - (n - 1 - i) * x)

**Complexity.** O(n) time, O(n) space for the answer.

<!-- code: left_and_right_sums -->

## The general form

*Sum of distances from each point to all others: sort, then prefix sums on each side.*

- 1685 Sum of Absolute Differences in a Sorted Array.
- 2615 Sum of Distances.
- 462 Minimum Moves to Equal Array Elements II.

## Edge cases

- All numbers equal (all zeros).

## Related problems

- 2615, 462.
