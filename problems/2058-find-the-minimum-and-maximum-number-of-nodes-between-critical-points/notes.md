## The task

A *critical point* in a linked list is a node (not the first or last) that is a strict local maximum or minimum.
Return `[smallest distance, largest distance]` between two critical points, or `[-1, -1]` if there are fewer than two.

## Background

**One pass with the previous value.** Note each critical position.

- The **largest** distance is between the first and the last critical point.
- The **smallest** distance is always between two critical points that come one after another, so compare each new
  one with the previous.

## Approaches

### 1. Walk the list with the previous value; record the first and the latest critical position; the smallest gap is the closest consecutive pair, the largest is last minus first

**Complexity.** O(n) time, O(1) space.

<!-- code: track_critical_points -->

## The general form

*Min and max gap among marked positions: consecutive pairs give the min, the extremes give the max.*

- 2058 Find the Minimum and Maximum Number of Nodes Between Critical Points.
- 162 Find Peak Element.

## Edge cases

- Fewer than two critical points.
- Equal neighbours (not critical).

## Related problems

- 162.
