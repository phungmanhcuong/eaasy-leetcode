## The task

Return the area of the largest triangle formed by any three of the given points (at most 50 points).

## Background

**The area of a triangle from coordinates: the cross product.** For points `A`, `B`, `C`:

```text
2 · area = | (B − A) × (C − A) | = | (x_B − x_A)(y_C − y_A) − (x_C − x_A)(y_B − y_A) |
```

Expanded, this is the **shoelace formula**
`½ |x₁(y₂ − y₃) + x₂(y₃ − y₁) + x₃(y₁ − y₂)|`. Advantages over "base × height" or Heron's formula: no square
roots, no divisions, **exact in integers** (only the final halving produces a fraction), and it is 0 exactly
for collinear points.

**The sign carries information.** Without the absolute value, the cross product is positive when `A → B → C`
turns counter-clockwise and negative when it turns clockwise. This *orientation test* is the basic predicate of
computational geometry: convex hulls (587), segment intersection, point-in-polygon, checking that points are
collinear (1232) or form a boomerang (1037).

**Brute force is right here.** With n ≤ 50 there are at most 19 600 triples.

**For large n.** The largest triangle always has its vertices on the **convex hull**; after computing the hull
(O(n log n)), a rotating-calipers style search finds the best triangle in O(h²) or better for `h` hull points.

`itertools.combinations` enumerates the triples in Python; three nested loops do it in Java.

## Approaches

### 1. Compute the area of every triple of points with the cross product

**Complexity.** O(n³) time, O(1) space.

<!-- code: all_triples_shoelace -->

## The general form

*Geometry with the cross product (orientation, area):*

- 812 Largest Triangle Area.
- 1037 Valid Boomerang, 1232 Check If It Is a Straight Line (cross product = 0).
- 587 Erect the Fence (convex hull by orientation tests).
- 223 Rectangle Area, 836 Rectangle Overlap (axis-aligned shapes).
- 149 Max Points on a Line (slopes as reduced fractions).

## Edge cases

- Collinear triples (area 0).
- Negative coordinates.
- Exactly three points.

## Related problems

- 1037 Valid Boomerang, 587 Erect the Fence, 976 Largest Perimeter Triangle.
