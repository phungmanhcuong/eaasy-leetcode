## The task

Visit the points in the given order. Each second you move one unit horizontally, vertically, or
**diagonally** (one unit in both directions at once). Return the minimum total time.

## Background

**One leg at a time.** The points must be visited in order, so the total is the sum of the times between
consecutive points.

**Time for one leg = max(|dx|, |dy|).** Move diagonally until one coordinate matches (that takes
`min(|dx|, |dy|)` seconds), then go straight for the rest (`|dx − dy|` seconds). Together that is
`max(|dx|, |dy|)`. It cannot be faster, because each second changes each coordinate by at most 1.

This distance is called the **Chebyshev distance** (how a king moves on a chessboard). Without diagonal
moves it would be the Manhattan distance `|dx| + |dy|`.

**Related:** 1131 (Manhattan tricks), 1222 (king and queens), 3102.

## Approaches

### 1. With diagonal moves, going from one point to the next takes max(|dx|, |dy|) seconds

**Complexity.** O(n) time, O(1) space.

<!-- code: sum_of_max_steps -->

## The general form

*Grid distances: Manhattan (4 directions) vs Chebyshev (8 directions).*

- 1266 Minimum Time Visiting All Points.
- 1131 Maximum of Absolute Value Expression.
- 1162 As Far from Land as Possible.

## Edge cases

- A single point (0).
- Repeated points.
- Purely diagonal, horizontal or vertical legs.

## Related problems

- 1131, 1162.
