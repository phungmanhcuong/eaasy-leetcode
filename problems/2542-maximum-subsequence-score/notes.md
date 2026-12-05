## The task

Choose `k` indexes. The score is (sum of their `nums1` values) × (minimum of their `nums2` values). Return the largest
score.

## Background

**Fix the minimum.** Sort the pairs by `nums2`, largest first. When we reach pair `i`, every pair seen so far has
`nums2` at least `nums2[i]`. So if `i` is in the group, `nums2[i]` is the minimum, and the best choice for the other
`k − 1` members is the largest `nums1` values seen so far.

**A min-heap keeps the `k` largest `nums1`** seen so far and their sum: push the new value, and drop the smallest when the
heap gets too big.

## Approaches

### 1. Go through the pairs in decreasing order of nums2; the current nums2 is then the minimum of any group chosen so far; keep the k largest nums1 values seen in a min-heap and their sum; score = sum * current nums2

**Complexity.** O(n log n).

<!-- code: min_fixed_heap -->

## The general form

See [problem 1383](../1383-maximum-performance-of-a-team/README.md): "sum of one key × min of another": sort by the min
key, keep the best sums with a heap.

- 2542 Maximum Subsequence Score.
- 1383 Maximum Performance of a Team.

## Edge cases

- `k = 1` (the best single product).

## Related problems

- 1383.
