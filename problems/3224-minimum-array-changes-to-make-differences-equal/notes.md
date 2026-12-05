## The task

The array has even length and values from 0 to `k`. You may change any number to any value from 0 to `k`. Make
`|nums[i] − nums[n − 1 − i]|` the same `X` for every mirror pair, with the fewest changes.

## Background

**Cost of one pair for a target `X`.** For a pair `a ≤ b`:

- 0 changes if `X = b − a`;
- 1 change if `X` is at most `max(b, k − a)` (move `a` down to 0 or `b` up to `k` gives the biggest reach);
- 2 changes otherwise (change both).

**All targets at once.** Each pair adds a simple step pattern over `X`. A difference array adds all patterns in O(1) per pair; one pass of
running sums gives the total cost for every `X`.

## Approaches

### 1. For each mirror pair (a, b), the cost is 0 if X = |a - b|, 1 if one change can reach X (X up to max(a, b, k - a, k - b)), else 2; add these costs over all X at once with a difference array and take the cheapest X

**Complexity.** O(n + k).

<!-- code: target_costs -->

## The general form

*Choose one shared target: write each item's cost as ranges over the target, add them with a difference array.*

- 3224 Minimum Array Changes to Make Differences Equal.
- 1674 Minimum Moves to Make Array Complementary.

## Edge cases

- All pairs already agree (0).

## Related problems

- 1674.
