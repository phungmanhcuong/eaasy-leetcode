## The task

A grid has guards and walls. A guard sees every cell in the four straight directions until a wall or another guard blocks
the view. Count the cells that are free (not a guard or wall) and not seen.

## Background

**Walk each guard's four rays** and mark cells as seen. A ray stops at a wall or a guard (another guard's own rays cover
the cells beyond it).

## Approaches

### 1. From every guard, walk in each of the 4 directions marking cells as seen until a wall or another guard blocks; count the cells that are not walls, guards or seen

**Complexity.** O(guards · (m + n)) in the worst case.

<!-- code: mark_rays -->

## The general form

*Line-of-sight in a grid: walk rays from each source until something blocks.*

- 2257 Count Unguarded Cells in the Grid.
- 1222 Queens That Can Attack the King.

## Edge cases

- A guard right next to a wall.

## Related problems

- 1222.
