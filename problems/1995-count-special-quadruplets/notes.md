## The task

Count quadruplets of indexes `a < b < c < d` with `nums[a] + nums[b] + nums[c] = nums[d]`.

## Background

**With at most 50 numbers, four loops are fine** (O(n⁴) ≈ 230,000 combinations).

**Faster: split the equation.** `nums[a] + nums[b] = nums[d] − nums[c]`. Go through `b` from right to left. Keep a
count of all differences `nums[d] − nums[c]` with `b < c < d` (when `b` moves left, the pairs with `c = b + 1` become
allowed). For each `a < b`, look up `nums[a] + nums[b]`. O(n²).

## Approaches

### 1. Go through c from right to left; keep how often each value of nums[d] - nums[c] appears for d > c; for each pair a < b < c, add the count of nums[a] + nums[b]

**Complexity.** O(n²) time and space.

<!-- code: count_differences -->

## The general form

*Count quadruplets with a sum rule: split into two pairs and meet in the middle with a count map.*

- 1995 Count Special Quadruplets.
- 454 4Sum II.

## Edge cases

- No quadruplet (0).

## Related problems

- 454.
