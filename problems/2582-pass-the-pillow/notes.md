## The task

`n` people stand in a line; person 1 holds a pillow. Every second it passes to the next person; at either end the direction
turns around. Who holds it after `time` seconds?

## Background

**It repeats.** Going to the end and back takes `2(n − 1)` seconds. Reduce `time` by that, then: in the first `n − 1`
seconds it moves forward (person `t + 1`), after that it comes back (person `2n − 1 − t`).

## Approaches

### 1. The pillow goes to the end and back every 2(n - 1) seconds; reduce time by that cycle, then it is either still going forward or already coming back

**Complexity.** O(1).

<!-- code: bounce -->

## The general form

*Back-and-forth movement: reduce by the round-trip length, then read off the direction.*

- 2582 Pass the Pillow.
- 2069 Walking Robot Simulation II.

## Edge cases

- A whole number of round trips (back at person 1).

## Related problems

- 2069.
