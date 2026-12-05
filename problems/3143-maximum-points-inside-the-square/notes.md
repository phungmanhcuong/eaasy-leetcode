## The task

Each point has a letter tag. Draw a square centred at the origin (sides parallel to the axes) that contains no two points with the same
tag. Return the most points it can contain.

## Background

**Size of a point.** A point is inside the square of half-size `r` when `max(|x|, |y|) ≤ r`. Call that number its distance.

**The limit.** For each tag, the square may hold at most one of its points, so it must stop before that tag's **second**-closest point. The
square's limit is the smallest of these second distances over all tags.

**Count.** Every tag's closest point that is below the limit fits.

## Approaches

### 1. A point fits a square of half-size r when max(|x|, |y|) <= r; for each tag, the square must stop before its second-closest point; take the smallest such limit over all tags and count the points strictly inside it

**Complexity.** O(n).

<!-- code: second_closest -->

## The general form

*"Grow a shape until a conflict": find the first conflict distance, count what fits before it.*

- 3143 Maximum Points Inside the Square.
- 1828 Queries on Number of Points Inside a Circle.

## Edge cases

- Two points with the same tag at the same distance (0 points).

## Related problems

- 1828.
