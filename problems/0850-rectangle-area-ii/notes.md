## The task

Return the total area covered by a set of axis-aligned rectangles (overlaps counted once), modulo 10⁹ + 7.
Coordinates go up to 10⁹; there are at most 200 rectangles.

## Background

Adding the areas double-counts overlaps, and inclusion-exclusion over subsets is exponential. Two standard
techniques handle unions of rectangles.

**1. Coordinate compression: a small grid with weighted cells.** Only the rectangles' own `x` and `y`
coordinates matter: between two consecutive distinct `x` values (and likewise `y`), nothing changes. Sort the
distinct coordinates; they define a grid of at most `(2n − 1) × (2n − 1)` cells of **varying sizes**. Mark each
cell covered by some rectangle (a rectangle covers a contiguous block of cells), then add up
`width × height` of the marked cells. O(n³) for marking with n = 200: 6.4 · 10⁷ in the worst case, usually far
less.

**2. Sweep line.** Move a vertical line from left to right. It only changes at the rectangles' left and right
edges (events). Between two consecutive events the set of rectangles cut by the line is fixed, so the area of
that vertical strip is

```text
(length of the union of the active y-intervals) × (x-distance to the next event)
```

Maintain the active y-intervals; at each event compute the union length (sort and merge: problem 56), add the
strip, then apply the event. O(n) events × O(n log n) per union = O(n² log n).

**The scalable version** keeps the active intervals in a **segment tree** over the compressed y-coordinates,
storing for each node a cover count and the covered length: each event becomes O(log n), the whole sweep
O(n log n). (The "count + covered length" node is a classic that needs no lazy push-down.)

**The modulus.** The true area can reach 10¹⁸: exact in Python, and in Java the products must be formed in
`long` and reduced as they are accumulated.

## Approaches

### 1. Sweep a vertical line over the x-events; between two events add (covered y-length) * (x-distance)

**Complexity.** O(n² log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: sweep_line_active_intervals -->

### 2. Compress both coordinates, mark the covered cells of the small grid, add up their true areas

**Complexity.** O(n³) time, O(n²) space.

**Choose it when** simplicity matters and `n` is small.

<!-- code: compressed_grid -->

## The general form

*Geometry on huge coordinates with few objects: compress the coordinates; sweep one axis and solve a 1-D
problem on the other.*

- 850 Rectangle Area II (union area).
- 223 Rectangle Area (two rectangles), 836 Rectangle Overlap.
- 218 The Skyline Problem (sweep with the maximum height).
- 391 Perfect Rectangle (corner parity or sweep).
- 56 Merge Intervals (the 1-D union used inside the sweep), 699 Falling Squares.

## Edge cases

- Identical or nested rectangles.
- Rectangles that only touch.
- Total areas up to 10¹⁸ (they fit in a signed 64-bit integer; reduce while accumulating).
- A single rectangle.

## Related problems

- 223 Rectangle Area, 218 The Skyline Problem, 391 Perfect Rectangle, 56 Merge Intervals.
