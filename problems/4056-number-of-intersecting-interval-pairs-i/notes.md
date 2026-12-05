## The task

Count the pairs of closed intervals that share at least one point.

## Background

**The overlap test.** Two intervals share a point exactly when the larger of the two starts is at most the smaller of the two ends. With at most 100
intervals, test every pair.

## Approaches

### 1. Two closed intervals meet exactly when the larger start is at most the smaller end; check every pair

**Complexity.** O(n²).

<!-- code: check_pairs -->

## The general form

*Interval overlap: max of starts ≤ min of ends.*

- 4056 Number of Intersecting Interval Pairs I.
- 986 Interval List Intersections.

## Edge cases

- Intervals that only touch at an endpoint (they count).

## Related problems

- 986.
