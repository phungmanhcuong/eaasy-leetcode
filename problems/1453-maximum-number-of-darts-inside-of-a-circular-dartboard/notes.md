## The task

Darts lie at integer points. Place a dartboard (a circle of radius `r`) anywhere to cover as many darts as
possible (darts on the edge count). Return that number.

## Background

**Only a few circles need to be tried.** Take any best circle. Slide it until a dart touches its edge, then
rotate it around that dart until a second dart touches the edge. No dart leaves the circle during these
moves. So some best circle has **two darts on its edge**, unless only one dart fits at all.

**Circles of radius `r` through two points.** If two darts are at most `2r` apart, exactly two such circles
exist (one on each side of the line between them; they coincide when the darts are exactly `2r` apart). Their
centres lie on the perpendicular bisector, at distance `h = √(r² − (d/2)²)` from the midpoint.

**So:** for each pair of darts, compute the two centres and count the darts inside (with a small tolerance
for rounding errors). With `n ≤ 100`: about 10⁶ checks.

**Faster (O(n² log n)):** an angular sweep around each dart.

## Approaches

### 1. Some best circle has two darts on its edge (or holds just one dart); try both circles of radius r through every pair of darts and count the darts inside

**Complexity.** O(n³) time, O(1) space.

<!-- code: circles_through_pairs -->

## The general form

*Best placement of a shape: an optimal placement can be shifted until it touches some points; try only those
placements.*

- 1453 Maximum Number of Darts Inside of a Circular Dartboard.
- 149 Max Points on a Line.

## Edge cases

- One dart.
- Darts exactly `2r` apart (one circle).
- Only one dart fits (1).

## Related problems

- 149.
