## The task

Given distinct points in the plane, return the minimum area of **any** rectangle (sides need not be parallel
to the axes) whose corners are among the points, or 0 if there is none. Answers within 10⁻⁵ are accepted.

## Background

Problem [939](../0939-minimum-area-rectangle/README.md) used the fact that an axis-parallel rectangle is
fixed by one diagonal. A tilted rectangle is not, so a different characterisation is needed.

**Characterisation 1: diagonals.** A quadrilateral is a rectangle iff its diagonals **bisect each other and
have equal length**. So: for every pair of points compute

```text
key = (x₁ + x₂, y₁ + y₂, (x₁ − x₂)² + (y₁ − y₂)²)        doubled midpoint and squared length: all integers
```

and group the pairs by key. Any two segments in one group are the two diagonals of a rectangle. With
diagonals `p₁p₂` and `p₃p₄`, the sides at corner `p₁` go to `p₃` and `p₄`:

```text
area = |p₁p₃| · |p₁p₄|
```

O(n²) pairs; the pairs inside a group are compared with each other.

**Characterisation 2: a right-angled corner.** Choose a corner `O` and two other points `A`, `B` with
`(A − O) · (B − O) = 0` (dot product: perpendicular). The fourth corner must be `A + B − O`; look it up in a
hash set. The area is `|A − O| · |B − O| = |cross(A − O, B − O)|`, an **integer** for integer points. O(n³)
for n ≤ 50.

**Exact arithmetic.** Keys and the perpendicularity test use only integers (doubling the midpoint avoids
halves; squared lengths avoid roots). Floating point enters only in the final area of approach 1. Comparing
floating-point midpoints or lengths for equality is the classic way to get this problem wrong.

**Geometry toolkit used here:**

```text
dot(u, v)   = uₓvₓ + u_yv_y     = 0  ⇔ perpendicular
cross(u, v) = uₓv_y − u_yvₓ     = signed area of the parallelogram;  = 0 ⇔ parallel
```

The same tools decide 593 (valid square), 1037 (boomerang: non-collinear), 587 (convex hull), 149.

## Approaches

### 1. Group point pairs by (midpoint, squared length): two pairs in the same group are the diagonals of a rectangle

**Complexity.** O(n²) segments; O(n³) in the worst case when many share a group.

**Choose it when** asked this question.

<!-- code: group_diagonals -->

### 2. For every corner and two other points forming a right angle there, look up the fourth corner

**Complexity.** O(n³) time, O(n) space; all-integer.

<!-- code: right_angle_corner -->

## The general form

See [problem 939](../0939-minimum-area-rectangle/README.md): fix a determining part of the shape and hash
the rest.

- 963 Minimum Area Rectangle II (any orientation).
- 939 Minimum Area Rectangle (axis-parallel).
- 593 Valid Square, 2013 Detect Squares.
- 1037 Valid Boomerang, 149 Max Points on a Line.
- 812 Largest Triangle Area (cross product).

## Edge cases

- No rectangle; fewer than four points (0).
- Parallelograms that are not rectangles (diagonals bisect each other but differ in length).
- Collinear points.
- Several rectangles sharing a centre.

## Related problems

- 939 Minimum Area Rectangle, 593 Valid Square, 149 Max Points on a Line.
