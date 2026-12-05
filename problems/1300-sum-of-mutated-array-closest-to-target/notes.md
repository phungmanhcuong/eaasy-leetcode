## The task

Choose an integer `value`. Every element larger than `value` is lowered to `value`. Make the sum of the
array as close to `target` as possible. Return that `value` (the smaller one if two are equally close).

## Background

**The capped sum grows with the cap.** Raising the cap never lowers any element. So the capped sum is a
non-decreasing function of the cap, and we look for the cap where it crosses `target`.

**Method 1: binary search.** Find the smallest cap whose capped sum is at least `target`. The best answer is
that cap or the one just below it; compare the two distances (ties go to the smaller cap).

**Method 2: sort and spread the budget.** Sort the array. Go through the values from small to large,
keeping the budget that is left after the values already passed. At each value, ask: if all the remaining
values were capped at the same level, would an even share of the budget fit at or under the current value?

- If yes, the best cap is that share **rounded down or rounded up**. Compute the real capped sum for both
  whole numbers and pick the closer one (the smaller on a tie). Rounding alone is not enough: rounding up
  may lift the cap above the current value, which changes which values are capped (for `[1, 5, 10]` and
  target 12 the share is 5.5, and the answer is 6 because `1 + 5 + 6 = 12`).
- If no, the current value is not capped: subtract it from the budget and move on.

If you run out of values, no cap is needed: return the largest element.

**Related "binary search for the best parameter" problems:** 875, 1283, 1011, 2187.

## Approaches

### 1. Sort; walk the values, and at each step check whether the remaining budget spread evenly over the rest fits below the current value

**Complexity.** O(n log n) time.

<!-- code: sort_and_spread -->

### 2. Binary search the cap value; the capped sum only grows with the cap; compare the two caps around the target

**Complexity.** O(n log max) time.

<!-- code: binary_search_cap -->

## The general form

*Find a parameter that makes a monotone function closest to a target.*

- 1300 Sum of Mutated Array Closest to Target.
- 875 Koko Eating Bananas, 1283 Find the Smallest Divisor Given a Threshold.
- 1011 Capacity To Ship Packages Within D Days.

## Edge cases

- Target larger than the full sum (no cap: the maximum).
- Two caps equally close (the smaller one).
- A very small target (cap 0).

## Related problems

- 875, 1283, 1011.
