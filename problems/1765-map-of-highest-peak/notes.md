## The task

Assign a height to every cell: water cells are 0, and neighbouring cells may differ by at most 1. Make the
highest point as high as possible. (Any valid answer with that highest point is accepted; the one below is the
natural one.)

## Background

**A cell can be at most as high as its distance to the nearest water.** Each step away from water can only add
1. And setting every cell to exactly that distance is valid (neighbours differ by at most 1).

**Distances from many starting points at once: a multi-source BFS.** Put every water cell in the queue at the
start with distance 0, then spread outward. Each cell gets its distance to the nearest water.

**Related:** 542 (01 matrix), 994 (rotting oranges), 1162.

## Approaches

### 1. Start a BFS from every water cell at once; each land cell's height is its distance to the nearest water

**Complexity.** O(m · n) time and space.

<!-- code: bfs_from_water -->

## The general form

*Distance to the nearest of many sources: one BFS starting from all of them.*

- 1765 Map of Highest Peak.
- 542 01 Matrix.
- 994 Rotting Oranges.

## Edge cases

- A grid that is all water except a few cells.

## Related problems

- 542, 994.
