## The task

Return the largest `(nums[i] − nums[j]) · nums[k]` over `i < j < k`, or 0 if every such value is negative.

## Background

**The array is tiny** (at most 100 numbers), so try every triple. For the large version, see
[problem 2874](../2874-maximum-value-of-an-ordered-triplet-ii/README.md), which does it in one pass.

## Approaches

### 1. The array has at most 100 numbers, so try every i < j < k and keep the best (nums[i] - nums[j]) * nums[k], or 0

**Complexity.** O(n³).

<!-- code: all_triples -->

## The general form

*Small input: try every combination.*

- 2873 Maximum Value of an Ordered Triplet I.
- 2874 Maximum Value of an Ordered Triplet II.

## Edge cases

- Increasing array (0).

## Related problems

- 2874.
