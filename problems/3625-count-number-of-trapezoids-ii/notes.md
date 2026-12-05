## The task

Count the 4-point sets (from at most 500 points) that form a trapezoid: a convex quadrilateral with at least one pair of parallel sides.

## Background

**Two parallel sides.** Every pair of points is a segment. A trapezoid's two parallel sides are two segments with the same direction that lie on
different lines. So count pairs of segments with the same direction, minus pairs on the same line.

**Parallelograms are counted twice** (they have two pairs of parallel sides). A parallelogram's diagonals cross at their shared midpoint. So count
pairs of segments with the same midpoint, minus those on the same line (same midpoint and same direction), and subtract that once.

**Keys.** A direction is `(dx, dy)` divided by their gcd with one sign. A line is its direction plus `dy · x − dx · y`, which is the same for every
point on it. Midpoints are kept doubled (`x1 + x2`, `y1 + y2`) to stay whole numbers.

## Approaches

### 1. Every pair of points is a segment; a trapezoid is two parallel segments on different lines, so count pairs with the same slope minus pairs on the same line; parallelograms are counted twice, so subtract them once: they are pairs of segments with the same midpoint (as diagonals) that are not on the same line

**Complexity.** O(n²).

<!-- code: parallel_segments -->

## The general form

*Count shapes by their defining pairs (here: parallel segments), then fix double counts (here: parallelograms).*

- 3625 Count Number of Trapezoids II.
- 3623 Count Number of Trapezoids I.

## Edge cases

- Three points on one line.
- A parallelogram (counted once).

## Related problems

- 3623, 149.
