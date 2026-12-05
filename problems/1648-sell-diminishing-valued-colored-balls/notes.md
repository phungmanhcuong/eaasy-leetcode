## The task

You have balls of several colours; `inventory[i]` balls of colour `i`. A ball's price is the number of balls
of its colour **still left** (so the first sale of a colour with 5 balls earns 5, then 4, …). Sell exactly
`orders` balls for the most money, modulo 10⁹ + 7.

## Background

**Always sell the most expensive ball.** That means repeatedly selling from the colour with the most balls
left. In the end, every colour is sold down to roughly the same price level `T`.

**Find that level with binary search.** For a price `T`, the number of balls priced `≥ T` is
`sum of max(0, inventory[i] − T + 1)`. Find the highest `T` where this is at least `orders`.

**Then add up the money with formulas.** Each colour above `T` is sold from `inventory[i]` down to `T + 1`: an
arithmetic series `(first + last) · count / 2`. Whatever orders are still left are sold at exactly `T`.

**Why not a heap?** `orders` can be 10⁹, far too many single sales.

## Approaches

### 1. Binary search the lowest price we sell down to; sell everything above it with arithmetic-series sums, then the remaining orders at that price

**Complexity.** O(n log max) time, O(1) space.

<!-- code: price_floor -->

## The general form

*Repeatedly take the biggest item, many times: find the final level by binary search, sum the rest with
formulas.*

- 1648 Sell Diminishing-Valued Colored Balls.
- 1482 Minimum Number of Days to Make m Bouquets.
- 2233 Maximum Product After K Increments.

## Edge cases

- Selling every ball.
- One colour with a huge count (the modulus).

## Related problems

- 2233.
