## The task

Points are added one by one (repeats allowed). `count(point)` returns how many ways to choose three stored points
that, with the query point, form an axis-aligned square of positive area.

## Background

**Fix the opposite corner.** For a square with the query at one corner, the opposite corner `(px, py)` is a
stored point with `|px − x| = |py − y| ≠ 0`. Once it is chosen, the other two corners are fixed: `(px, y)` and
`(x, py)`. Multiply the three points' counts (repeats are different choices).

Store a count per distinct point and loop over the distinct points for each query.

## Approaches

### 1. Store how many times each point was added; for a query, every stored point on a diagonal (equal x and y distance, not zero) fixes a square, and the other two corners' counts multiply

**Complexity.** O(distinct points) per query.

<!-- code: diagonal_corner -->

## The general form

*Count shapes through a point: fix one more defining point; the rest are then determined.*

- 2013 Detect Squares.
- 939 Minimum Area Rectangle.

## Edge cases

- Repeated points (counts multiply).
- Zero-size "squares" (not counted).

## Related problems

- 939.
