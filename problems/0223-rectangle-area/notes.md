## The task

Two axis-parallel rectangles are given by their bottom-left and top-right corners. Return the total area they
cover together.

## Background

**Inclusion-exclusion.** The area of a union is the sum of the areas minus the area counted twice:

```text
|A ∪ B| = |A| + |B| − |A ∩ B|
```

**The overlap of two axis-parallel rectangles is found one dimension at a time.** A point lies in both
rectangles exactly when its x is in both x-ranges *and* its y is in both y-ranges. So the intersection is the
rectangle formed by the intersection of the x-intervals and the intersection of the y-intervals.

**Overlap of two intervals.** `[a1, a2]` and `[b1, b2]` intersect in

```text
[ max(a1, b1), min(a2, b2) ]        length = min(a2, b2) − max(a1, b1), if positive
```

One formula covers every arrangement (partial overlap, containment, disjoint) with no case analysis; a
non-positive length means "no overlap". This expression is the workhorse of all interval problems (56, 57, 252,
986).

**The trap.** If the rectangles are apart in **both** directions, both lengths are negative, and their product
is *positive*: a phantom overlap. Each length must be tested (or clamped to 0) **before** multiplying.

Decomposing a d-dimensional box problem into d independent interval problems works for intersection; it does
*not* work for union of many rectangles (the union is not a box), which needs a sweep (850 Rectangle Area II).

## Approaches

### 1. Area A + area B − overlap, with the overlap from two 1-D intervals

**Complexity.** O(1).

<!-- code: inclusion_exclusion -->

## The general form

*Overlap of axis-parallel boxes = overlap of intervals in each coordinate:*

- 836 Rectangle Overlap: do they overlap at all (both lengths positive).
- 223 Rectangle Area: union of two.
- 850 Rectangle Area II, 391 Perfect Rectangle: many rectangles: sweep line, or corner counting.
- 986 Interval List Intersections, 56 Merge Intervals: the one-dimensional formula on lists.
- 2 / 3-set inclusion-exclusion in counting problems (1201 Ugly Number III: multiples of a, b or c).

## Edge cases

- Disjoint rectangles, in x, in y, or in both (the negative × negative trap).
- Rectangles that touch along an edge or at a corner (overlap 0).
- One rectangle inside the other; identical rectangles.
- A rectangle of zero area.

## Related problems

- 836 Rectangle Overlap, 850 Rectangle Area II, 56 Merge Intervals, 986 Interval List Intersections.
