## The task

Same as [problem 2908](../2908-minimum-sum-of-mountain-triplets-i/README.md), but with up to 10⁵ numbers: return the smallest
`nums[i] + nums[j] + nums[k]` over `i < j < k` with `nums[i] < nums[j] > nums[k]`, or −1.

## Background

**Fix the peak.** For a peak at `j`, the best left partner is the smallest number before `j`, and the best right partner is the
smallest number after `j`. If both are smaller than the peak, it is a mountain.

**Keep the minimums.** A pass from the back stores the smallest number after each index. A running minimum gives the smallest
number before it.

## Approaches

### 1. Try each number as the peak; the best left partner is the smallest number before it and the best right partner is the smallest number after it; keep prefix and suffix minimums

**Complexity.** O(n).

<!-- code: min_on_both_sides -->

## The general form

*Best triple around a middle item: fix the middle, use prefix and suffix minimums (or maximums).*

- 2909 Minimum Sum of Mountain Triplets II.
- 2908 Minimum Sum of Mountain Triplets I.

## Edge cases

- No mountain (−1).

## Related problems

- 2908.
