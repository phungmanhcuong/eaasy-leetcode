## The task

You may swap one stretch `[left, right]` between the two arrays (or swap nothing). The score is the larger of the two
array sums afterwards. Return the best score.

## Background

**Swapping a stretch into `nums1` changes its sum by `Σ (nums2[i] − nums1[i])` over the stretch.** So the best swap for
`nums1` is the stretch with the largest sum of differences: the maximum subarray problem, solved with Kadane's algorithm.
A negative best gain means "swap nothing".

**Try both directions:** improve `nums1` with parts of `nums2`, or the other way round.

## Approaches

### 1. Swapping a stretch into nums1 gains (nums2 - nums1) on that stretch: the best gain is a maximum subarray sum (Kadane); do it for both arrays and take the better total

**Complexity.** O(n).

<!-- code: best_swap_gain -->

## The general form

See [problem 53](../0053-maximum-subarray/README.md): "change one stretch": the best stretch is a maximum subarray of the
gains.

- 2321 Maximum Score Of Spliced Array.
- 53 Maximum Subarray.

## Edge cases

- Swapping nothing is best.

## Related problems

- 53.
