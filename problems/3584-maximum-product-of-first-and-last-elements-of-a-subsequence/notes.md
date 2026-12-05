## The task

Pick a subsequence of exactly `m` numbers. Return the largest possible product of its first and last number.

## Background

**Only the ends matter.** The first number at `i` and the last at `j` work whenever `j − i ≥ m − 1` (the numbers in between fill the middle).

**Best partner.** For each last index `j`, the best first number is the largest one allowed (if `nums[j]` is positive) or the smallest (if negative).
Keep both as running values while `j` moves right.

## Approaches

### 1. Only the first and last picked numbers matter, and they must be at least m - 1 apart; for each last index j, pair it with the largest or smallest number at index j - m + 1 or earlier (one of them gives the best product)

**Complexity.** O(n).

<!-- code: best_partner_so_far -->

## The general form

*Best pair at least some distance apart: running max and min of the allowed partners.*

- 3584 Maximum Product of First and Last Elements of a Subsequence.
- 1014 Best Sightseeing Pair.

## Edge cases

- `m = 1` (a number times itself).
- Negative numbers.

## Related problems

- 1014.
