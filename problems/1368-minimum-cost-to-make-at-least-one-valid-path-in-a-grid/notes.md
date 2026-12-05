## The task

Every cell of the grid has an arrow (right, left, down or up). Walking the way the arrow points is free;
changing a cell's arrow costs 1. Return the least total cost to walk from the top-left to the bottom-right
cell.

## Background

**Think of it as a map with free roads and toll roads.** From each cell there are four moves: the one along
the arrow costs 0, the other three cost 1 (you change the arrow once and walk).

**0-1 BFS.** When every move costs 0 or 1, use a double-ended queue:

- after a **free** move, put the new cell at the **front** (it is just as close as the current cell);
- after a **paid** move, put it at the **back**.

Cells then come out in order of their cost, like Dijkstra's algorithm but without a heap. O(m · n).

**Why changing an arrow only once per cell is enough.** A shortest path never needs to visit a cell twice,
so each cell's arrow is used at most once.

**Related 0-1 BFS problems:** 2290 (remove obstacles), 1263 (push a box), 1824.

## Approaches

### 1. Moving the way the arrow points costs 0, any other direction costs 1; 0-1 BFS with a deque finds the cheapest path

**Complexity.** O(m · n) time and space.

<!-- code: zero_one_bfs -->

## The general form

*Shortest path when every step costs 0 or 1: 0-1 BFS (deque).*

- 1368 Minimum Cost to Make at Least One Valid Path in a Grid.
- 2290 Minimum Obstacle Removal to Reach Corner.
- 1263 Minimum Moves to Move a Box to Their Target Location.

## Edge cases

- A single cell (0).
- Arrows already forming a path (0).
- Arrows that all point the wrong way.

## Related problems

- 2290, 1263.
