## The task

The array has even length and numbers from 1 to `limit`. In one move you can replace any number by any value
from 1 to `limit`. Make the array *complementary*: every pair `nums[i] + nums[n − 1 − i]` has the same sum.
Return the fewest moves.

## Background

**Try every target sum `T`** (from 2 to `2 · limit`). For one pair `(a, b)` with `a ≤ b`:

- `T = a + b`: 0 moves;
- `a + 1 ≤ T ≤ b + limit`: 1 move (change just one of them);
- otherwise: 2 moves.

**Adding this up for all pairs and all `T` is too slow** (10⁵ pairs × 2 · 10⁵ sums). But each pair's cost only
**changes** at 4 points as `T` grows. Record those changes in a *difference array*, then one running sum
gives the total cost for every `T`.

**Related difference-array problems:** 1109, 1589, 2381.

## Approaches

### 1. For every pair, count the moves needed for each possible target sum (0, 1 or 2) with a difference array over all sums from 2 to 2 * limit; take the smallest total

**Complexity.** O(n + limit) time, O(limit) space.

<!-- code: moves_per_target -->

## The general form

*Cost as a step function of a parameter, summed over many items: mark where each item's cost changes
(difference array), then sweep.*

- 1674 Minimum Moves to Make Array Complementary.
- 1109 Corporate Flight Bookings.
- 1589 Maximum Sum Obtained of Any Permutation.

## Edge cases

- Already complementary (0).
- Pairs that need both numbers changed.

## Related problems

- 1109, 1589.
