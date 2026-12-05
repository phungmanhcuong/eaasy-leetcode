## The task

Same as [problem 3380](../3380-maximum-area-rectangle-with-point-constraints-i/README.md), with up to 2 · 10⁵ points: the largest rectangle with
four given points as corners and no other point inside or on its border.

## Background

**The sides are neighbours.** On a valid rectangle's left side, the two corners are next to each other in their column (nothing between them).
The same holds for the right side, with the same two `y` values. And no point may lie strictly between the two columns within that `y` range.

**Sweep the columns from left to right.** A Fenwick tree counts the points seen so far by their `y`. For every pair of neighbouring points
`(y1, y2)` in a column, remember the column and how many points were in `[y1, y2]` at that moment. When the same pair shows up in a later column,
the rectangle is valid if that count has not changed (no point arrived in between).

## Approaches

### 1. A valid rectangle's left and right sides are pairs of points that are next to each other in their own column, with the same two y values; sweep the columns from left to right, remember for each y-pair the last column it appeared in and how many points were in that y-range then, and accept it if no point arrived in between

**Complexity.** O(n log n).

<!-- code: column_sweep -->

## The general form

*"Empty rectangle" checks for many candidates: sweep one axis and count with a Fenwick tree on the other.*

- 3382 Maximum Area Rectangle With Point Constraints II.
- 3380 Maximum Area Rectangle With Point Constraints I.

## Edge cases

- A point in the middle of a rectangle (not valid).

## Related problems

- 3380.
