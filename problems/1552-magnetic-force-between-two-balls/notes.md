## The task

Baskets stand at the given positions. Put `m` balls into different baskets so that the **smallest** distance
between any two balls is as large as possible. Return that distance.

## Background

**Check one gap at a time.** "Can I place `m` balls with every gap at least `g`?" is easy: sort the
baskets, put a ball in the first one, then in each next basket that is at least `g` past the last ball.
Placing as early as possible leaves the most room for the rest.

**If gap `g` works, every smaller gap works too.** So binary search for the largest `g` that works.

This is the "binary search on the answer" pattern from
[problem 1011](../1011-capacity-to-ship-packages-within-d-days/README.md), here searching for a largest value
instead of a smallest one.

## Approaches

### 1. Binary search the smallest allowed gap; for a gap, place balls greedily from the left whenever the gap allows and check that m fit

**Complexity.** O(n log n) to sort, plus O(n log(range)) for the search.

<!-- code: search_min_gap -->

## The general form

*Maximise the minimum (or minimise the maximum): binary search the value with a greedy check.*

- 1552 Magnetic Force Between Two Balls.
- 1011 Capacity To Ship Packages Within D Days.
- 2226 Maximum Candies Allocated to K Children.

## Edge cases

- `m = 2` (the two ends).
- `m` equal to the number of baskets (the smallest neighbour gap).

## Related problems

- 1011, 2226.
