## The task

Same as [problem 3025](../3025-find-the-number-of-ways-to-place-people-i/README.md), but with up to 1000 points: count the pairs where A is
upper-left of B and no other point is in their rectangle.

## Background

**Sort the points** by `x`, and by `y` from high to low when `x` is equal. Then every possible B comes after A in this order.

**Scan the points after A.** A point B (not higher than A) is a good partner if no point between A and B in the scan sits inside the
rectangle. Such a point would be at most as high as A and at least as high as B. So keep the highest `y` accepted so far: B is good
exactly when it is higher than that.

## Approaches

### 1. Sort by x (and by y from high to low on ties); for each A, scan the points after it: a point B not higher than A counts if it is higher than every such point seen so far, otherwise something blocks the rectangle

**Complexity.** O(n²).

<!-- code: sorted_scan -->

## The general form

*"Empty rectangle between two points": sort by one coordinate, then track the best other coordinate while scanning.*

- 3027 Find the Number of Ways to Place People II.
- 3025 Find the Number of Ways to Place People I.

## Edge cases

- Points with the same `x`.

## Related problems

- 3025.
