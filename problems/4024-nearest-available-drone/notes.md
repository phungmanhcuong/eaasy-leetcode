## The task

Return the index of the closest drone (Manhattan distance) that can reach the target within its range; the smallest index on a tie; −1 if none can.

## Background

**One pass.** Skip drones out of range; keep the closest so far, replacing it only by a strictly closer one so ties keep the earlier index.

## Approaches

### 1. Check each drone's Manhattan distance against its range and keep the closest one that reaches (the first on a tie)

**Complexity.** O(n).

<!-- code: closest_reachable -->

## The general form

*Best item under a filter with a tie-break: one pass with a strict comparison.*

- 4024 Nearest Available Drone.
- 1779 Find Nearest Point That Has the Same X or Y Coordinate.

## Edge cases

- No drone in range (−1).

## Related problems

- 1779.
