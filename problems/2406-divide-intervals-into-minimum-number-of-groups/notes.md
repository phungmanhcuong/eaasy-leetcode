## The task

Split intervals `[left, right]` (both ends included) into the fewest groups so that no two intervals in a group overlap
(sharing an end point counts as overlapping).

## Background

**The answer is the most intervals covering one point.** All of them need different groups, and a greedy assignment never
needs more (like booking meeting rooms).

**Sweep the events.** Sort the starts and the ends. Walking through the starts in order, close every interval that ended
**strictly before** this start; then open the new one. Track the most open at once.

## Approaches

### 1. The fewest groups equals the most intervals covering one point; sort the start and end events and sweep (an interval ending at x still overlaps one starting at x)

**Complexity.** O(n log n).

<!-- code: sweep_events -->

## The general form

*Fewest groups of non-overlapping intervals = the most intervals covering one point.*

- 2406 Divide Intervals Into Minimum Number of Groups.
- 1094 Car Pooling.

## Edge cases

- Intervals that only touch (they overlap here).

## Related problems

- 1094.
