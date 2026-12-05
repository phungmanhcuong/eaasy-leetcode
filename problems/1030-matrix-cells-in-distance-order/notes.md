## The task

List all cells of a `rows × cols` grid ordered by increasing **Manhattan distance** from
`(rCenter, cCenter)`. Cells at equal distance may come in any order.

## Background

**Sort by a key.** Generate the cells, sort by `|r − r₀| + |c − c₀|`: O(RC log RC), and the natural first
answer.

**The keys are small integers: bucket sort.** Distances range over `0 … rows + cols − 2`. Put each cell into
the bucket of its distance and concatenate the buckets: O(RC), no comparisons. Whenever sort keys come from
a small range, counting / bucket sort removes the logarithm (75, 274, 347, 451, 1122).

**BFS produces the same order.** A breadth-first search from the centre over the 4-neighbour grid visits
cells in order of distance: Manhattan distance *is* the shortest-path distance on an unobstructed grid.

**Ring walk.** The cells at distance `d` form a diamond; they can be enumerated directly ring by ring
without storing buckets, clipping at the grid boundary.

**Checking.** The order within one distance is free: the tests verify that every cell appears exactly once
and that the distances are non-decreasing.

## Approaches

### 1. List all cells and sort them by Manhattan distance to the centre

**Complexity.** O(RC log(RC)) time.

**Choose it when** simplicity matters.

<!-- code: sort_cells -->

### 2. Bucket the cells by distance (at most R + C different values) and concatenate the buckets

**Complexity.** O(RC) time and space.

**Choose it when** a linear-time ordering is requested.

<!-- code: bucket_by_distance -->

## The general form

*Order grid cells by distance from a point: sort, bucket, or BFS.*

- 1030 Matrix Cells in Distance Order.
- 973 K Closest Points to Origin (Euclidean, top k).
- 542 01 Matrix, 1162 As Far from Land as Possible (BFS distances).
- 885 Spiral Matrix III (another order of visiting all cells from a start).

## Edge cases

- A single cell.
- The centre in a corner or on an edge.
- One row or one column.

## Related problems

- 973 K Closest Points to Origin, 885 Spiral Matrix III, 542.
