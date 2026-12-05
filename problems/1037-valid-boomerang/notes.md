## The task

Three points form a *boomerang* if they are all distinct and **not on one straight line**. Decide whether
the given three points do.

## Background

**Collinearity without division.** The slope comparison `(y₁ − y₀)/(x₁ − x₀) = (y₂ − y₀)/(x₂ − x₀)` fails on
vertical lines (division by zero) and invites rounding errors. Cross-multiplying gives the **cross
product** of the two vectors from the first point:

```text
cross = (x₁ − x₀)(y₂ − y₀) − (y₁ − y₀)(x₂ − x₀)
```

- `cross = 0`  ⇔  the vectors are parallel  ⇔  the three points are collinear;
- `|cross| / 2` is the area of the triangle.

**Coincident points are covered.** If two points are equal, one vector is zero (or the two vectors are
equal) and the cross product is 0: no separate distinctness test is needed.

**Sign.** A positive cross product means a counter-clockwise turn `p₀ → p₁ → p₂`, a negative one a clockwise
turn: the orientation test at the heart of convex hulls (587), segment intersection, and polygon convexity
(469).

## Approaches

### 1. Three points form a boomerang iff the cross product of the two edge vectors from the first point is non-zero

**Complexity.** O(1).

<!-- code: cross_product -->

## The general form

See [problem 963](../0963-minimum-area-rectangle-ii/README.md): dot and cross products in integer
arithmetic.

- 1037 Valid Boomerang (collinearity).
- 1232 Check If It Is a Straight Line (the same test for many points).
- 812 Largest Triangle Area (the magnitude).
- 587 Erect the Fence (orientation), 149 Max Points on a Line.

## Edge cases

- Two or three identical points.
- Vertical and horizontal lines.
- Nearly collinear points (integers keep the test exact).

## Related problems

- 1232, 812 Largest Triangle Area, 149.
