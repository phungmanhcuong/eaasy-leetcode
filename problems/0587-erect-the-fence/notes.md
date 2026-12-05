## The task

Trees stand at given points in a garden. Fence the garden with the shortest rope that encloses **all** trees and
return the trees that lie exactly **on** the fence (corners and trees along its straight sides).

## Background

The shortest enclosing fence is the **convex hull** of the points: the smallest convex polygon containing them
(picture a rubber band snapped around nails). This is the standard computational-geometry problem; two tools
are needed.

**Tool 1: the orientation test (cross product).** For three points `o, a, b`,

```text
cross = (a.x − o.x)·(b.y − o.y) − (a.y − o.y)·(b.x − o.x)
```

is positive when the path `o → a → b` turns **left** (counter-clockwise), negative when it turns right, and
zero when the three points are collinear. It uses only integer arithmetic: no angles, no division, no rounding.

**Tool 2: Andrew's monotone chain.** Sort the points by `x` (then `y`). Build the **lower hull** by scanning
left to right with a stack: before pushing a point, pop while the last two stack points and the new point make
a **right turn** (the middle point would then lie inside the hull). Build the **upper hull** the same way,
scanning right to left. Together they are the hull, in counter-clockwise order.

The stack discipline is the same as in the monotonic-stack problems (84, 496): each point is pushed and popped
at most once per pass, so after the O(n log n) sort the scans are linear.

**This problem's twist: keep collinear points.** The usual hull keeps only corners and pops on `cross ≤ 0`. Here
trees on the straight sides must be returned too, so pop only on a **strict** right turn (`cross < 0`).

**Degenerate inputs.** If all points lie on one line, the lower and the upper pass both contain every point;
the two end points always appear in both passes. Remove duplicates before returning (a set). With three or
fewer points everything is on the hull.

**Alternatives.** Gift wrapping (Jarvis march) is O(n·h) for a hull of `h` points and needs careful handling of
collinear points; Graham scan sorts by angle around a pivot and has an awkward special case for collinear
points on the last edge. The monotone chain avoids both issues.

## Approaches

### 1. Andrew's monotone chain: sort the points, build the lower and the upper hull with a stack

**Complexity.** O(n log n) for the sort, O(n) for the two scans; O(n) space.

<!-- code: monotone_chain -->

## The general form

*Geometry with the cross product as the only primitive:*

- 587 Erect the Fence (convex hull, collinear points kept).
- 1924 Erect the Fence II (smallest enclosing **circle**: a different algorithm).
- 469 Convex Polygon (all turns have the same sign).
- 149 Max Points on a Line (collinearity: cross product = 0, or reduced slopes).
- 963 Minimum Area Rectangle II, 812 Largest Triangle Area (area = |cross| / 2).
- 1232 Check If It Is a Straight Line.

## Edge cases

- One, two or three trees.
- All trees on one line (every tree is on the fence).
- Trees on the sides of the hull between two corners (included).
- Interior trees (excluded).

## Related problems

- 149 Max Points on a Line, 469 Convex Polygon, 812 Largest Triangle Area, 1232 Check If It Is a Straight Line.
