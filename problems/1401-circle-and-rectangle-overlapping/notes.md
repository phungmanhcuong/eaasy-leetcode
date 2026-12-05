## The task

Do a circle (centre and radius) and an axis-aligned rectangle (bottom-left and top-right corners) share at
least one point?

## Background

**Find the rectangle point closest to the circle's centre.** Clamp each coordinate of the centre into the
rectangle's range: `x` into `[x1, x2]`, `y` into `[y1, y2]`. If the centre is inside, the closest point is
the centre itself (distance 0).

**They overlap exactly when that point is within the radius.** Compare squared distances so no square roots
(and no rounding) are needed.

**"Clamp to find the nearest point"** also answers distance questions between boxes and points in games and
graphics.

## Approaches

### 1. The rectangle's closest point to the circle's centre is the centre clamped into the rectangle; they overlap iff that point is within the radius

**Complexity.** O(1).

<!-- code: clamp_center -->

## The general form

*Geometry with axis-aligned boxes: clamp coordinates.*

- 1401 Circle and Rectangle Overlapping.
- 836 Rectangle Overlap.
- 223 Rectangle Area.

## Edge cases

- The centre inside the rectangle.
- Touching exactly at an edge or a corner.

## Related problems

- 836, 223.
