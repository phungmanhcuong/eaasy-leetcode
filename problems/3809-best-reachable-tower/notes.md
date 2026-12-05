## The task

Among towers within Manhattan distance `radius` of `center`, return the coordinates of the one with the highest quality (smaller coordinates on a
tie), or `[-1, -1]`.

## Background

**Filter, then pick the best** by (highest quality, smallest x, smallest y).

## Approaches

### 1. Keep the reachable tower (Manhattan distance at most radius) with the highest quality, breaking ties by the smaller coordinates

**Complexity.** O(n).

<!-- code: best_in_range -->

## The general form

*Best item under a filter with tie-breaks: one pass with a comparison key.*

- 3809 Best Reachable Tower.
- 1620 Coordinate With Maximum Network Quality.

## Edge cases

- No tower in reach (`[-1, -1]`).

## Related problems

- 1620.
