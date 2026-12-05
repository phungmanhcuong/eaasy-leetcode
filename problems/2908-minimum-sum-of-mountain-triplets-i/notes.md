## The task

A *mountain triplet* is `i < j < k` with `nums[i] < nums[j]` and `nums[k] < nums[j]`. Return the smallest sum of a mountain
triplet, or −1.

## Background

**The array is tiny** (at most 50 numbers), so try every triple. For the big version, see
[problem 2909](../2909-minimum-sum-of-mountain-triplets-ii/README.md).

## Approaches

### 1. The array has at most 50 numbers, so try every i < j < k with nums[i] < nums[j] > nums[k] and keep the smallest sum

**Complexity.** O(n³).

<!-- code: all_triples -->

## The general form

*Small input: try every combination.*

- 2908 Minimum Sum of Mountain Triplets I.
- 2909 Minimum Sum of Mountain Triplets II.

## Edge cases

- No mountain (−1).

## Related problems

- 2909.
