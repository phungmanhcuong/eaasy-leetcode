## The task

Return the leftmost index where the sum of the numbers to its left equals the sum of the numbers to its right, or
−1.

## Background

**Same as [problem 724](../0724-find-pivot-index/README.md).** Keep the left sum; the right sum is
`total − left − nums[i]`.

## Approaches

### 1. Walk left to right keeping the left sum; index i works when left sum equals total - left sum - nums[i]

**Complexity.** O(n).

<!-- code: left_vs_right -->

## The general form

See [problem 724](../0724-find-pivot-index/README.md): left sum versus right sum.

- 1991 Find the Middle Index in Array.
- 724 Find Pivot Index.

## Edge cases

- The first or last index.
- No such index (−1).

## Related problems

- 724.
