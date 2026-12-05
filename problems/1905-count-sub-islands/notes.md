## The task

Count the islands of `grid2` that lie completely on land in `grid1` (every cell of the island is land in `grid1`
too).

## Background

**Flood-fill each island of `grid2`**, as in [problem 200](../0200-number-of-islands/README.md), and check every cell
against `grid1`. Keep filling even after finding a bad cell, so the whole island is marked as visited.

## Approaches

### 1. Flood-fill each island of grid2; it is a sub-island if every one of its cells is land in grid1

**Complexity.** O(m · n).

<!-- code: flood_and_check -->

## The general form

See [problem 200](../0200-number-of-islands/README.md): flood fill, checking a condition on every cell.

- 1905 Count Sub Islands.
- 200 Number of Islands.
- 1254 Number of Closed Islands.

## Edge cases

- An island that is partly over water in `grid1`.

## Related problems

- 200, 1254.
