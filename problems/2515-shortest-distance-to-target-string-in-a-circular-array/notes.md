## The task

The words form a circle. From `startIndex`, you move one step left or right at a time. Return the fewest steps to reach a
word equal to `target`, or −1.

## Background

**Distance on a circle.** Two positions `d` apart can be reached in `d` steps one way or `n − d` the other way. Check
every position holding the target.

## Approaches

### 1. For every index holding the target, the distance from the start going around the circle is min(|i - start|, n - |i - start|); return the smallest, or -1

**Complexity.** O(n).

<!-- code: circular_distance -->

## The general form

*Distance on a circle of size n: min(d, n − d).*

- 2515 Shortest Distance to Target String in a Circular Array.
- 1184 Distance Between Bus Stops.

## Edge cases

- The start already holds the target (0).
- Target missing (−1).

## Related problems

- 1184.
