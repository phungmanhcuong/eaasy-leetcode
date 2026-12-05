## The task

A point is *valid* if it shares its x or its y with your location. Return the index of the nearest valid point
(Manhattan distance), the smallest index on ties, or −1.

## Background

**One scan.** Check each point; keep the best valid one. Using "strictly smaller" keeps the earliest index on
ties.

## Approaches

### 1. Keep points that share x or y; track the smallest Manhattan distance, the lowest index on ties

**Complexity.** O(n).

<!-- code: scan_points -->

## The general form

*Best item under a filter: one scan with a tie-break.*

- 1779 Find Nearest Point That Has the Same X or Y Coordinate.
- 1725 Number Of Rectangles That Can Form The Largest Square.

## Edge cases

- No valid point (−1).
- A point at your own location (distance 0).

## Related problems

- 1725.
