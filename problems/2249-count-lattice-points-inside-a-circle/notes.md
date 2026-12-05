## The task

Count the points with whole-number coordinates that lie inside or on at least one of the circles.

## Background

**The grid is small.** Centres are at most 100 and radii at most `min(x, y)`, so every circle fits inside the square
0..200. Check every point there (about 40,000) against the circles, and count it once if any circle holds it.

(Python collects points circle by circle in a set instead, which avoids checking far-away points.)

## Approaches

### 1. Coordinates are small, so check every lattice point in the box around all circles: count it if it is inside (or on) at least one circle

**Complexity.** O(200 · 200 · circles).

<!-- code: points_in_box -->

## The general form

*Small coordinates: check every point instead of doing geometry.*

- 2249 Count Lattice Points Inside a Circle.
- 1828 Queries on Number of Points Inside a Circle.

## Edge cases

- Overlapping circles (count shared points once).

## Related problems

- 1828.
