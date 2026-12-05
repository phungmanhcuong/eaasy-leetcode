## The task

A circular track has sectors `1 … n`. A runner starts at `rounds[0]` and runs (always forward) to
`rounds[1]`, then to `rounds[2]`, and so on. Return the sectors visited most often, in increasing order.

## Background

**Only the first start and the last end matter.** The middle points just say where the runner passes; the
runner simply keeps running forward from `rounds[0]` to the final `rounds[−1]`. That run consists of some full
laps (which visit every sector the same number of times) plus one partial stretch from the start to the end.
The sectors on that stretch get one extra visit.

**If the stretch wraps around** past sector `n`, it covers `start … n` and `1 … end`.

## Approaches

### 1. Full laps visit every sector equally, so only the stretch from the first start to the final end gets one extra visit

**Complexity.** O(n).

<!-- code: start_to_end -->

## The general form

*Many laps around a circle: full laps cancel out; only the leftover stretch matters.*

- 1560 Most Visited Sector in a Circular Track.
- 1535 Find the Winner of an Array Game.

## Edge cases

- The stretch wraps past sector `n`.
- Start equals end (one sector).

## Related problems

- 1535.
