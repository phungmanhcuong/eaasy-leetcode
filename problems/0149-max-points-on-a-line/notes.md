## The task

Given distinct points with integer coordinates, return the largest number of them that lie on one straight line.

## Background

**Fix one point, classify the others by direction.** All lines through a fixed point `P` are distinguished by
their slope. So for each `P`, group the other points by the slope of the segment from `P`; the largest group,
plus `P`, is the best line through `P`. A hash map does the grouping: O(n) per point, O(n²) in total. This is the
"canonical key" idea of problem 49 with a geometric key.

**The key must be exact.** The obvious key, `dy / dx` as a floating-point number, is wrong twice:

- vertical lines divide by zero;
- different slopes can round to the same `double`, and equal slopes computed differently can differ. The test
  case with coordinates near 94 911 151 is built to break it: the two slopes differ by about 10⁻¹⁶.

Use the **direction vector as a reduced fraction**: divide `(dx, dy)` by `gcd(|dx|, |dy|)` and fix the sign (for
example `dx > 0`, or `dx = 0` and `dy > 0`), because `(1, 2)` and `(−1, −2)` describe the same line. The pair of
integers is an exact, hashable key. "Never compare slopes as floats; compare fractions as integers" is the first
rule of computational geometry on integer data.

**Without division at all: the cross product.** Three points `A, B, C` are collinear exactly when

```text
(Bx − Ax)(Cy − Ay) − (By − Ay)(Cx − Ax) = 0
```

(the signed area of the triangle is zero). It uses only multiplication and subtraction, so it is exact in
integers; the products need 64 bits when coordinates are large.

**Only look forward.** A line's best count is found when the loop is at the first of its points (in index
order), so the inner loop can start at `j = i + 1`.

## Approaches

### 1. For each point, group the others by their reduced direction

**Complexity.** O(n²) map operations plus a gcd per pair (logarithmic); O(n) memory for one map at a time.

**Choose it when** asked this question.

<!-- code: slope_map -->

### 2. Every pair defines a line; count the points on it with cross products

**Complexity.** O(n³) time (n ≤ 300: about 4.5 million triples), O(1) memory.

**Choose it when** you want the version with no hashing and no gcd; it is the reference to test approach 1
against.

<!-- code: triples -->

## The general form

*Exact geometry on integer points:*

- **Collinearity, orientation, convexity:** the sign of a cross product (587 Erect the Fence, 1037 Valid
  Boomerang, 469 Convex Polygon).
- **Grouping by direction:** reduced fractions as keys (149, 2280 Minimum Lines to Represent a Line Chart, 1232
  Check If It Is a Straight Line).
- **Grouping by distance:** squared distances, never square roots (447 Number of Boomerangs, 593 Valid Square).
- **Counting rectangles / squares:** hash the points or the diagonals (939 Minimum Area Rectangle, 2013 Detect
  Squares).

## Edge cases

- One point (answer 1); two points (answer 2).
- Vertical and horizontal lines.
- Points on opposite sides of the anchor (direction sign).
- Nearly equal slopes with large coordinates.

## Related problems

- 1232 Check If It Is a Straight Line, 447 Number of Boomerangs, 939 Minimum Area Rectangle, 356 Line Reflection.
