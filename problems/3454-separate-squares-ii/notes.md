## The task

Same as [problem 3453](../3453-separate-squares-i/README.md), but now overlapping parts count only once: split the *union* of the squares into two
equal areas with the lowest horizontal line.

## Background

**Sweep from bottom to top.** Each square gives two events: its bottom edge (it starts covering its x range) and its top edge (it stops). Between
two event heights, the covered width stays the same, so the union area of that strip is `width × height`.

**Covered width.** A segment tree over the sorted x coordinates counts, for each x gap, how many squares cover it, and keeps the total covered
width.

**Two sweeps.** The first sweep adds up the whole union area. The second stops in the strip where the area below reaches half, and finds the exact
height inside it: `y = strip bottom + (half − area so far) / width`.

## Approaches

### 1. Sweep upwards over the square edges; a segment tree over x keeps how much width is covered by at least one square; add up the union area strip by strip, then sweep again and stop inside the strip where the area reaches half

**Complexity.** O(n log n).

<!-- code: union_sweep -->

## The general form

*Area of a union of rectangles: sweep line plus a segment tree that keeps the covered length.*

- 3454 Separate Squares II.
- 850 Rectangle Area II.

## Edge cases

- Squares inside other squares.

## Related problems

- 3453, 850.
