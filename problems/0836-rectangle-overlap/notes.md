## The task

Axis-aligned rectangles are given as `[x1, y1, x2, y2]` (bottom-left and top-right corners). Decide whether two
rectangles **overlap**: their intersection has positive area. Touching at an edge or a corner does not count.

## Background

**Reduce two dimensions to two one-dimensional questions.** Axis-aligned rectangles overlap iff their
projections overlap on the x-axis **and** on the y-axis. Each projection is an interval, and two open intervals
`(a1, a2)` and `(b1, b2)` overlap iff

```text
a1 < b2  and  b1 < a2
```

(the interval test of problems 729 and 252, with strict inequalities because touching does not count).

**Formulation 1: "not separated".** Overlap fails exactly when a separating line exists: one rectangle is
entirely left, right, below or above the other. Four comparisons; negate. This is the **separating-axis
principle**, which for convex polygons in general tests the edge directions as candidate axes.

**Formulation 2: compute the intersection.** The common region is

```text
[max(x1, x1'), min(x2, x2')] × [max(y1, y1'), min(y2, y2')]
```

and it is a real rectangle iff both extents are positive. This form also yields the **area** of the overlap
(problem 223) and generalises to the intersection of many rectangles (take the max of the lower bounds and the
min of the upper bounds).

**Overflow.** Coordinates go up to 10⁹ in magnitude: a difference can exceed 32 bits; compare instead of
subtracting, or subtract in 64 bits.

## Approaches

### 1. Two rectangles overlap unless one lies entirely to the left of, right of, above or below the other

**Complexity.** O(1).

**Choose it when** asked this question.

<!-- code: not_separated -->

### 2. The intersection has positive width and positive height

**Complexity.** O(1).

**Choose it when** the overlap region itself is needed next.

<!-- code: positive_intersection -->

## The general form

*Axis-aligned boxes: handle each axis as an interval problem.*

- 836 Rectangle Overlap (do they overlap).
- 223 Rectangle Area (area of the union via the intersection).
- 391 Perfect Rectangle, 850 Rectangle Area II (many rectangles: sweep line).
- 729 My Calendar I, 252 Meeting Rooms (one axis).
- 1401 Circle and Rectangle Overlapping (clamp the centre to the box).

## Edge cases

- Sharing only an edge or a corner (false).
- One rectangle inside the other; identical rectangles (true).
- Overlap in one axis only (false).
- Large coordinates (differences beyond 32 bits).

## Related problems

- 223 Rectangle Area, 850 Rectangle Area II, 729 My Calendar I.
