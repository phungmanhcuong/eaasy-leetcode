## The task

Each rectangle has its bottom-left corner at `(0, 0)` and is given by its length and height. For each point, count the
rectangles that contain it (edges count).

## Background

**A rectangle holds `(x, y)` when length ≥ x and height ≥ y.** That is two conditions at once, which is hard in general.

**Heights are tiny (at most 100).** So group the rectangles by height and sort the lengths in each group. For a point,
look only at the groups with height ≥ y, and binary search how many lengths are ≥ x.

## Approaches

### 1. Heights are at most 100: keep a sorted list of lengths for each height; for a point, go through the heights at or above its y and binary search how many lengths are at least its x

**Complexity.** O(n log n + q · 100 · log n).

<!-- code: lengths_per_height -->

## The general form

*Two conditions, one with a small range: group by the small one, binary search the other.*

- 2250 Count Number of Rectangles Containing Each Point.
- 1828 Queries on Number of Points Inside a Circle.

## Edge cases

- A point on a rectangle's edge (counted).

## Related problems

- 1828.
