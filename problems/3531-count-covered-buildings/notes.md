## The task

Buildings sit on grid points. A building is *covered* if there is another building directly to its left, right, above and below (any distance
away, on the same row or column). Count the covered buildings.

## Background

**Only the extremes matter.** There is a building to the left of `(x, y)` on its row exactly when the leftmost building of that row is further
left. The same holds for the other three sides. So record, for each row and column, the smallest and largest coordinate, then check each building.

## Approaches

### 1. A building is covered when it is strictly between the leftmost and rightmost buildings of its row and strictly between the top and bottom ones of its column; record those four extremes per row and column, then check each building

**Complexity.** O(b).

<!-- code: inside_both_ways -->

## The general form

*"Is there something on each side along a line?": keep the min and max per line.*

- 3531 Count Covered Buildings.
- 2201 Count Artifacts That Can Be Extracted.

## Edge cases

- A row with only two buildings (neither is inside).

## Related problems

- 2201.
