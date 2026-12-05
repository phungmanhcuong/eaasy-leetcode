## The task

Ice cream bars have prices. With `coins` to spend, how many bars can you buy?

## Background

**Buy the cheapest bars first.** Each bar counts the same, so cheap ones give the most bars for the money.

## Approaches

### 1. Sort the prices and buy from the cheapest until the coins run out

**Complexity.** O(n log n) (O(n + max price) with counting sort).

<!-- code: cheapest_first -->

## The general form

*Most items within a budget, every item worth the same: take the cheapest first.*

- 1833 Maximum Ice Cream Bars.
- 1710 Maximum Units on a Truck.

## Edge cases

- Not enough coins for any bar (0).

## Related problems

- 1710.
