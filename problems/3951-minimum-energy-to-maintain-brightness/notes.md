## The task

`n` bulbs stand in a row; an on bulb lights its own spot and its two neighbours. At every time unit inside some interval, at least `brightness` spots
must be lit. Each on bulb costs 1 per time unit. Return the least total cost.

## Background

**Bulbs per time unit.** One bulb lights at most 3 spots, so at least `⌈b / 3⌉` bulbs are needed. That many is always enough: put bulbs on every third
spot starting at spot 1. They light 3 spots each until the row runs out, and `b ≤ n`.

**How many time units?** Merge the intervals (sort by start, join overlapping or touching ones) and add up the merged lengths. Times can reach 10⁹, so
count with 64-bit integers.

The answer is `⌈b / 3⌉ × (number of required time units)`.

## Approaches

### 1. One bulb lights at most 3 positions, and ceil(b / 3) bulbs can always light b positions; so every required time costs ceil(b / 3); merge the intervals to count the required times

**Complexity.** O(m log m) for `m` intervals.

<!-- code: bulbs_times_time -->

## The general form

*Cost per unit times number of units: solve one unit, then count units (here by merging intervals).*

- 3951 Minimum Energy to Maintain Brightness.
- 56 Merge Intervals.

## Edge cases

- Overlapping or touching intervals (counted once).

## Related problems

- 56.
