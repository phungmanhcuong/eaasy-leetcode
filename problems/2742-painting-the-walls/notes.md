## The task

There are two painters. The paid painter paints wall `i` in `time[i]` units for `cost[i]`. The free painter paints any wall
in 1 unit for free, but only while the paid painter is busy. Paint all walls as cheaply as possible.

## Background

**What paying for a wall buys.** While the paid painter spends `time[i]` units on wall `i`, the free painter can paint
`time[i]` other walls. So paying for wall `i` takes care of `time[i] + 1` walls in total.

**A knapsack.** Choose paid walls so that together they take care of at least `n` walls, with the smallest total cost.
`best[c]` = the cheapest way to cover at least `c` walls; going from high `c` to low uses each wall at most once. Covering
more than `n` is fine, so counts are capped at `n`.

## Approaches

### 1. While the paid painter works on wall i for time[i], the free painter can paint time[i] other walls; so paying for wall i covers time[i] + 1 walls; find the cheapest set of paid walls covering at least n walls (a 0/1 knapsack on 'walls covered', capped at n)

**Complexity.** O(n²).

<!-- code: cover_knapsack -->

## The general form

*"Pay for some items, the rest come free in proportion": a knapsack on how much each paid item covers.*

- 2742 Painting the Walls.
- 879 Profitable Schemes.

## Edge cases

- One wall.

## Related problems

- 879.
