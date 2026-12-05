## The task

Stones lie at sorted positions. A frog goes from the first stone to the last and back, landing on each stone at most once.
The *cost* of a route is its longest jump. Return the smallest possible cost.

## Background

**Take every other stone.** Use the stones at even places on the way out and the odd ones on the way back. Every jump then
skips exactly one stone, so the cost is the biggest gap between stones two apart.

**Why nothing is better:** for any three stones in a row, the frog must jump over the middle one on one of the two trips,
so some jump spans at least the gap between stones two apart.

## Approaches

### 1. Go out on the stones at even places and come back on the odd ones (or the reverse); then the longest jump is the biggest gap between stones two apart

**Complexity.** O(n).

<!-- code: every_other -->

## The general form

*Out-and-back routes visiting each point once: alternate the points between the two trips.*

- 2498 Frog Jump II.
- 403 Frog Jump.

## Edge cases

- Two stones.

## Related problems

- 403.
