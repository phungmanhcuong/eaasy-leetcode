## The task

Pick a positive divisor `d`. Divide every number by `d`, **rounding up**, and add the results. Return the
smallest `d` for which this sum is at most `threshold`.

## Background

**The sum only goes down as `d` grows.** A bigger divisor never makes any rounded-up quotient bigger. So the
answers that work form a range `[best, ∞)`, and we want its left end: **binary search on `d`**.

**Search range.** `d = 1` gives the largest sum; `d = max(nums)` makes every quotient 1, so the sum is `n`,
which is within the threshold (the input guarantees `threshold ≥ n`).

**Rounding up with integers.** `⌈x / d⌉ = (x + d − 1) / d`.

**The same "binary search the smallest value that passes a monotone check" pattern:** 875 (Koko eating
bananas, which is nearly identical), 1011 (ship capacity), 410, 1482, 2187.

## Approaches

### 1. Binary search the smallest divisor whose sum of rounded-up quotients is within the threshold

**Complexity.** O(n log max) time, O(1) space.

<!-- code: binary_search_divisor -->

## The general form

See the table in [problem 875](../0875-koko-eating-bananas/README.md).

- 1283 Find the Smallest Divisor Given a Threshold.
- 875 Koko Eating Bananas.
- 1011 Capacity To Ship Packages Within D Days.
- 1482 Minimum Number of Days to Make m Bouquets.

## Edge cases

- Threshold equal to the number of elements (answer = the largest number).
- A large threshold (answer 1).
- A single number.

## Related problems

- 875, 1011, 1482.
