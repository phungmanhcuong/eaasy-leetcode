## The task

Items of kind 1 cost `cost1` and count for need 1; kind 2 cost `cost2` and count for need 2; a "both" item costs `costBoth` and counts for both. Buy
enough to cover `need1` and `need2`. Return the least cost.

## Background

**Only the number of "both" items matters.** With `x` of them, buy the rest separately: `x · costBoth + max(0, need1 − x) · cost1 + max(0, need2 − x)
· cost2`. This is made of straight pieces that only bend at `x = min(need1, need2)` and `x = max(need1, need2)`, so the cheapest `x` is `0` or one of
those two points.

## Approaches

### 1. Let x be the number of 'both' items; the total cost is a straight-line piece between the points x = 0, min(need1, need2) and max(need1, need2), so the cheapest choice is at one of those points

**Complexity.** O(1).

<!-- code: try_breakpoints -->

## The general form

*A cost made of straight pieces: check the points where it bends.*

- 3789 Minimum Cost to Acquire Required Items.
- 2240 Number of Ways to Buy Pens and Pencils.

## Edge cases

- Needs of 0.

## Related problems

- 2240.
