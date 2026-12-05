## The task

You walk across buildings from left to right. Going down is free. Going up by `d` needs either `d` bricks or
one ladder. Return the index of the farthest building you can reach.

## Background

**Ladders are worth the most on the biggest climbs.** A ladder covers any height, so it should go to the
largest climbs, and bricks to the small ones.

**But we do not know the future.** So decide as we go: give every climb a ladder at first, and keep the
ladder climbs in a min-heap. When there are more climbs than ladders, take back the ladder from the
**smallest** ladder climb and pay that climb with bricks instead. If the bricks run out, we cannot pass this
point.

This way, at every moment the ladders cover the largest climbs seen so far, which uses the fewest bricks.

**Related "keep the best k so far" greedies:** 630 (course schedule III), 871 (refuelling stops), 502.

## Approaches

### 1. Give each climb a ladder at first, keeping ladder climbs in a min-heap; when there are too many, pay the smallest ladder climb with bricks; stop when bricks run out

**Complexity.** O(n log ladders) time, O(ladders) space.

<!-- code: heap_of_ladder_climbs -->

## The general form

*Use a limited number of "free passes" on the biggest costs: a heap of the k largest costs so far.*

- 1642 Furthest Building You Can Reach.
- 871 Minimum Number of Refueling Stops.
- 630 Course Schedule III.

## Edge cases

- Only going down (reach the end).
- Stuck at the very first climb (0).

## Related problems

- 871, 630.
