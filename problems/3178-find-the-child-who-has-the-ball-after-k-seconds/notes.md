## The task

`n` children stand in a row; child 0 holds a ball. Each second it is passed to the next child; at either end the direction flips. Which
child holds it after `k` seconds?

## Background

**It repeats.** Going from child 0 to child `n − 1` and back takes `2(n − 1)` seconds. So only `k` modulo that matters. In the first half
of the trip the position is `t`; in the second half it is `2(n − 1) − t`.

## Approaches

### 1. The ball goes from child 0 to child n - 1 and back, a round trip of 2(n - 1) seconds; reduce k by that period and read the position going out or coming back

**Complexity.** O(1).

<!-- code: bounce -->

## The general form

*Back-and-forth motion: reduce time by the round-trip period.*

- 3178 Find the Child Who Has the Ball After K Seconds.
- 2582 Pass the Pillow.

## Edge cases

- `k` exactly a whole number of trips.

## Related problems

- 2582.
