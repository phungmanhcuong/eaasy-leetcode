## The task

Given distinct points in the plane, return the minimum area of a rectangle with sides **parallel to the
axes** whose four corners are all among the points, or 0 if there is none.

## Background

**An axis-parallel rectangle is determined by one diagonal.** If `(x1, y1)` and `(x2, y2)` are opposite
corners (`x1 ≠ x2`, `y1 ≠ y2`), the other two corners must be `(x1, y2)` and `(x2, y1)`. So:

```text
put all points in a hash set
for every pair of points with different x and different y:
    if (x1, y2) and (x2, y1) are present: area = |x1 − x2| · |y1 − y2|
```

O(n²) pairs with O(1) look-ups (n ≤ 500). Checking all quadruples would be O(n⁴).

**Encoding a point as a key.** Java has no tuple type: pack the coordinates into one `long`
(`x · 40001 + y` for coordinates up to 40,000), which is collision-free.

**Alternative: a sweep by columns.** Group the points by `x`. Processing the columns from left to right, every
pair `(y1, y2)` in the current column forms a rectangle with the **most recent** earlier column containing
the same pair (the nearest one gives the smallest width for that pair). A map `(y1, y2) → last x` supports
this. Cost: the sum over columns of (column size)², at most O(n²), and small when the columns are short.

**Reduction principle.** *Fix the part of the shape that determines the rest (a diagonal, a side, two
columns), and look the rest up in a hash structure.* It turns O(n⁴) into O(n²) here, O(n³) into O(n²) for 447
(boomerangs), and powers 2013 (detect squares) and 963 (rectangles in any orientation: diagonals with equal
midpoint and length).

## Approaches

### 1. Treat every pair of points as a diagonal and look up the other two corners in a hash set

**Complexity.** O(n²) time, O(n) space.

**Choose it when** asked this question.

<!-- code: diagonal_pairs -->

### 2. Sweep the columns in x order; for every pair of y values in a column remember the last column that had the same pair

**Complexity.** O(Σ column size²), at most O(n²).

**Choose it when** points concentrate on few rows or columns of moderate size.

<!-- code: column_pairs -->

## The general form

*Find geometric shapes among points by fixing a determining pair and hashing the rest:*

- 939 Minimum Area Rectangle (diagonal → two corners).
- 963 Minimum Area Rectangle II (any orientation: diagonals sharing midpoint and length).
- 2013 Detect Squares, 593 Valid Square.
- 447 Number of Boomerangs (distances from a centre).
- 149 Max Points on a Line (slopes from an anchor).

## Edge cases

- Fewer than four points; no rectangle (0).
- Collinear points (zero area is not a rectangle).
- Several rectangles sharing corners.
- Large coordinates (area up to 1.6 · 10⁹ fits in a 32-bit integer; products are computed in 64-bit).

## Related problems

- 963 Minimum Area Rectangle II, 2013 Detect Squares, 149 Max Points on a Line.
