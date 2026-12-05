## The task

For every `k × k` square inside the grid, return the smallest absolute difference between two different values in it (0 if all its values are
equal).

## Background

**Small grid.** At most 30 × 30, so for each square, sort its values and check neighbouring values in sorted order. The smallest gap between two
different values is always between sorted neighbours.

## Approaches

### 1. The grid is small: for each k x k window, collect its values, sort them, and take the smallest gap between two different neighbouring values (0 if all are equal)

**Complexity.** O(m · n · k² log k).

<!-- code: sort_each_window -->

## The general form

*Smallest gap among values: sort, then compare neighbours.*

- 3567 Minimum Absolute Difference in Sliding Submatrix.
- 530 Minimum Absolute Difference in BST.

## Edge cases

- All values equal (0).
- `k = 1` (every answer is 0).

## Related problems

- 530.
