## The task

Decide whether all the given (distinct) points lie on one straight line.

## Background

**Two points define the line; test the rest against it.** Let `d = P₁ − P₀`. Point `P` is on the line
through `P₀` and `P₁` iff `P − P₀` is parallel to `d`, i.e. the **cross product is zero**:

```text
dx · (y − y₀) − dy · (x − x₀) = 0
```

**Why not slopes.** Comparing `(y − y₀)/(x − x₀)` with `dy/dx` breaks on vertical lines (division by zero)
and suffers from rounding. Cross-multiplication is exact in integers and has no special cases.

**Same test as [problem 1037](../1037-valid-boomerang/README.md)** (three points), extended to `n` points
by fixing the first two as the reference.

**Size of the numbers.** Coordinates up to 10⁴: products up to 4 · 10⁸, within 32 bits.

**Related.** 149 (max points on a line: group by reduced slope), 2280 (minimum lines to represent a line
chart: count changes of direction after sorting), 587.

## Approaches

### 1. Every point must be collinear with the first two: the cross product of the two difference vectors is zero

**Complexity.** O(n) time, O(1) space.

<!-- code: cross_product_with_first_two -->

## The general form

See [problem 963](../0963-minimum-area-rectangle-ii/README.md): dot and cross products in integer
arithmetic.

- 1232 Check If It Is a Straight Line.
- 1037 Valid Boomerang.
- 149 Max Points on a Line.
- 2280 Minimum Lines to Represent a Line Chart.

## Edge cases

- Two points (always a line).
- Vertical and horizontal lines.
- Points listed out of order along the line.
- A point that is off by one unit far from the origin.

## Related problems

- 1037, 149, 2280.
