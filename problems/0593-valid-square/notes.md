## The task

Four points are given **in no particular order**. Decide whether they are the corners of a square (four equal
sides of positive length and four right angles).

## Background

**The points are unordered**, so "side from p1 to p2" has no meaning: which pairs are sides and which are
diagonals is unknown. Trying all orderings works (24 permutations) and is clumsy. A cleaner way uses a quantity
that **does not depend on the order**: the multiset of all pairwise distances.

**Six distances.** Four points have six pairs. In a square, four of them are sides (equal) and two are
diagonals (equal to each other and longer). Sort the six **squared** distances:

```text
d[0] = d[1] = d[2] = d[3]   (the sides)        d[4] = d[5]   (the diagonals)        d[0] > 0
```

**Why this is sufficient.**

- Four equal sides alone would allow a **rhombus**; a rhombus with equal diagonals is a square. (Equivalently,
  the diagonals of a square satisfy `diagonal² = 2·side²`, which follows here.)
- `d[0] > 0` excludes coincident points: four equal points have all distances 0 and would pass the equalities.
- A rectangle fails because its six distances take three different values.

**Squared distances keep everything in integers.** No square roots, no tolerance. (With coordinates up to 10⁴
the squared distances reach 8·10⁸, within 32 bits; using 64 bits costs nothing.)

**The method.** *Characterise a shape by invariants that ignore labelling* (sorted distances, distance counts,
a centroid), then compare. The same idea classifies triangles by sorted side lengths (2224-style problems),
finds boomerangs by equal distances (447), and tests whether two point sets are congruent.

## Approaches

### 1. The six pairwise squared distances: four equal sides and two equal, longer diagonals

**Complexity.** O(1).

<!-- code: six_distances -->

## The general form

*Recognise shapes from distances or cross products, in integers:*

- 593 Valid Square (sorted pairwise distances).
- 836 Rectangle Overlap, 223 Rectangle Area (axis-aligned comparisons).
- 1232 Check If It Is a Straight Line, 469 Convex Polygon (cross products).
- 939 / 963 Minimum Area Rectangle (pairs of points as diagonals, in a hash map).
- 447 Number of Boomerangs (equal distances from a centre).

## Edge cases

- Coincident points (never a square).
- A rhombus that is not a square; a rectangle that is not a square.
- A square rotated by any angle.
- Points given in an arbitrary order.

## Related problems

- 939 Minimum Area Rectangle, 447 Number of Boomerangs, 836 Rectangle Overlap, 1232.
