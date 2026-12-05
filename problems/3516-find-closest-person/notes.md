## The task

Person 1 is at `x`, person 2 at `y`, and person 3 at `z` on a line. Both walk to `z` at the same speed. Return 1 or 2 for whoever gets there first,
or 0 on a tie.

## Background

**Same speed, so compare distances.**

## Approaches

### 1. Compare |x - z| with |y - z|: the smaller one arrives first; equal means a tie

**Complexity.** O(1).

<!-- code: compare_distances -->

## The general form

*Races at equal speed: compare distances.*

- 3516 Find Closest Person.
- 1779 Find Nearest Point That Has the Same X or Y Coordinate.

## Edge cases

- A tie (0).

## Related problems

- 1779.
