## The task

Towers at integer points send signals with quality `q`. A tower within distance `radius` of a point gives it
`floor(q / (1 + d))`, where `d` is the straight-line distance. Return the integer point with the highest total,
choosing the smallest `x` (then `y`) on ties.

## Background

**The grid is tiny.** Coordinates go from 0 to 50, so there are only 51 × 51 = 2,601 points to try, each
checked against at most 50 towers.

**Ties.** Going through the points in increasing `(x, y)` order and replacing the best only when the new total
is **strictly** higher keeps the smallest point. If every total is 0, the answer is `[0, 0]`.

## Approaches

### 1. Try every integer point from (0, 0) to (50, 50); add each reachable tower's floor(q / (1 + distance)); keep the best, smallest coordinates on ties

**Complexity.** O(51² · towers).

<!-- code: try_all_points -->

## The general form

*Small search space: try every candidate.*

- 1620 Coordinate With Maximum Network Quality.
- 1515 Best Position for a Service Centre.

## Edge cases

- All qualities 0 (answer `[0, 0]`).
- Towers exactly at distance `radius` (they count).

## Related problems

- 1515.
