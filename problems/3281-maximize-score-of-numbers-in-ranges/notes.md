## The task

Choose one integer from each interval `[start[i], start[i] + d]`. Make the smallest difference between any two chosen numbers as large as
possible.

## Background

**Binary search the gap.** If a gap `g` can be reached, any smaller gap can too.

**Checking a gap.** Sort the intervals (they all have the same length, so this order is safe). Place each number as early as allowed: at its
interval start, or `g` after the previous number, whichever is later. If it falls past its interval end, `g` is too big.

## Approaches

### 1. Binary search the smallest gap g; to check g, sort the intervals and place each number as early as possible, but at least g after the previous one; g works if every number still fits in its interval

**Complexity.** O(n log n + n log(range)).

<!-- code: search_gap -->

## The general form

*"Make the smallest gap as big as possible": binary search the gap, place items greedily.*

- 3281 Maximize Score of Numbers in Ranges.
- 1552 Magnetic Force Between Two Balls.

## Edge cases

- `d = 0` (the numbers are fixed).

## Related problems

- 1552.
