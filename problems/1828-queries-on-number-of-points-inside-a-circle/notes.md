## The task

For each circle (centre and radius), count the points inside it or on its edge.

## Background

**Compare squared distances** with the squared radius: no square roots and no rounding. With 500 points and 500
circles, checking every pair is fine.

## Approaches

### 1. For each circle, count points with squared distance to the centre at most r squared

**Complexity.** O(q · n).

<!-- code: point_in_circle -->

## The general form

*"Is a point inside a circle?": compare squared distances.*

- 1828 Queries on Number of Points Inside a Circle.
- 1401 Circle and Rectangle Overlapping.

## Edge cases

- Points exactly on the edge (they count).

## Related problems

- 1401.
