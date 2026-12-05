## The task

Given axis-aligned rectangles `[x1, y1, x2, y2]`, decide whether together they form an **exact cover** of a
rectangular region: no gaps and no overlaps.

## Background

Checking every pair for overlap and then hunting for gaps is O(n²) or worse. Two cheap **invariants** together
characterise an exact cover.

**Invariant 1: area.** The sum of the small areas must equal the area of the bounding box (from the smallest
`x1, y1` to the largest `x2, y2`). Necessary, not sufficient: a gap and an overlap of the same size cancel.

**Invariant 2: corner parity.** Look at any point that is a corner of some rectangle. In an exact cover:

- a point **inside** the big rectangle or on its **edge** is a corner of **2 or 4** rectangles (where pieces
  meet, corners come in pairs: a T-junction has 2, a cross has 4);
- the **four corners of the bounding box** are each the corner of exactly **1** rectangle.

So if every corner is toggled in a set (insert if absent, remove if present), a perfect cover leaves **exactly
the four outer corners**.

```text
toggle set after all rectangles  ==  { (minX,minY), (minX,maxY), (maxX,minY), (maxX,maxY) }
and   Σ areas == (maxX − minX)·(maxY − minY)
```

**Why both are needed.** The parity test alone is fooled by a rectangle duplicated inside (its four corners
cancel themselves): the area test catches that. The area test alone is fooled by compensating gaps and
overlaps: the parity test catches those. Together they are sufficient (the standard proof goes through the fact
that with correct parity the pieces fit together like a jigsaw, and the area then excludes double layers).

**The method.** Replace a hard global geometric condition by quantities that are easy to accumulate and must
take specific values. The toggle set is the "XOR" idea of problem 136 applied to points.

**A different route** is a sweep line over x with an ordered set of active y-intervals, checking overlaps
directly: O(n log n), heavier to write, and the tool when the invariants do not suffice (for instance to *find*
the overlap).

## Approaches

### 1. Total area equals the bounding box, and every point except the four outer corners appears an even number of times

**Complexity.** O(n) expected time, O(n) space.

<!-- code: area_and_corners -->

## The general form

*Geometry by counting and parity instead of pairwise checks:*

- 391 Perfect Rectangle (area + corner parity).
- 223 Rectangle Area (inclusion-exclusion for two rectangles).
- 850 Rectangle Area II (union of many: sweep line + segment tree, or coordinate compression).
- 836 Rectangle Overlap, 939 Minimum Area Rectangle (corner pairs in a hash set).
- 218 The Skyline Problem (sweep line with a heap).

## Edge cases

- A single rectangle.
- Two identical rectangles (corners cancel completely; the area test rejects).
- A gap and an overlap of equal area.
- Negative coordinates; large areas (use 64-bit sums).

## Related problems

- 223 Rectangle Area, 850 Rectangle Area II, 836 Rectangle Overlap, 939 Minimum Area Rectangle.
