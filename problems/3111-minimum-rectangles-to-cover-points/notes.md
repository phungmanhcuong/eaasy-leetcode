## The task

Rectangles sit on the x-axis, can be as tall as you like, and each is at most `w` wide. Return the fewest rectangles that cover all points.

## Background

**Only x matters.** Height is free, so think of each rectangle as a stretch `[x, x + w]` on the x-axis.

**Greedy from the left.** The leftmost uncovered point must be covered by some stretch. Starting the stretch exactly at that point reaches
the furthest right.

## Approaches

### 1. Height does not matter; sort the x values; the leftmost uncovered point must be covered, so start a rectangle there and let it reach x + w

**Complexity.** O(n log n).

<!-- code: cover_left_first -->

## The general form

*Cover points with fixed-width pieces: start each piece at the first uncovered point.*

- 3111 Minimum Rectangles to Cover Points.
- 452 Minimum Number of Arrows to Burst Balloons.

## Edge cases

- `w = 0` (one rectangle per distinct x).

## Related problems

- 452.
