## The task

Split the numbers (all different, all positive) into two non-empty groups so that each group multiplies to `target`. Is it possible?

## Background

**Few numbers.** At most 12, so try all `2¹²` splits. In Java, stop multiplying once a product passes `target` (products can overflow).

## Approaches

### 1. There are at most 12 numbers, so try every way to split them into two groups; a split works when both groups multiply to the target (stop multiplying as soon as a product passes the target)

**Complexity.** O(2ⁿ · n).

<!-- code: split_by_mask -->

## The general form

*Small sets: try every subset.*

- 3566 Partition Array into Two Equal Product Subsets.
- 416 Partition Equal Subset Sum.

## Edge cases

- Products that overflow 64-bit numbers.

## Related problems

- 416.
