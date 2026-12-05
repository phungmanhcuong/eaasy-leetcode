## The task

Find the largest rectangle (sides parallel to the axes) whose four corners are given points and that has no other point inside it or on its
border. Return its area, or −1.

## Background

**Few points** (at most 10), so try every pair as the bottom-left and top-right corners. Check that the other two corners exist and that only
the four corners are inside or on the rectangle. For many points, see
[problem 3382](../3382-maximum-area-rectangle-with-point-constraints-ii/README.md).

## Approaches

### 1. At most 10 points, so try every pair as opposite corners; the other two corners must exist, and no other point may lie inside or on the rectangle

**Complexity.** O(n³).

<!-- code: check_corners -->

## The general form

*Small input: try every pair, check the rest.*

- 3380 Maximum Area Rectangle With Point Constraints I.
- 3382 Maximum Area Rectangle With Point Constraints II.

## Edge cases

- No rectangle at all (−1).

## Related problems

- 3382.
