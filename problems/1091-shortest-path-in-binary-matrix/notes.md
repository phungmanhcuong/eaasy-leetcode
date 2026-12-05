## The task

In an `n × n` binary matrix, a *clear path* goes from the top-left to the bottom-right cell through cells
with value 0, moving between cells that share an edge **or a corner** (8 directions). Return the number of
cells on the shortest clear path, or −1.

## Background

**Unit-cost shortest path: BFS.** All moves cost the same, so breadth-first search from the start visits
cells in order of distance; the first time the target is dequeued, its distance is minimal.

**Details that decide correctness.**

- **Eight neighbours.** Diagonal moves are allowed; enumerate `dr, dc ∈ {−1, 0, 1}` (the pair `(0, 0)` is
  harmless because the cell itself is already visited).
- **Blocked ends.** If the start or the target cell is 1 there is no path.
- **The answer counts cells**, not moves: the start has distance 1.
- **Mark when enqueuing**, not when dequeuing; otherwise a cell can enter the queue many times.
- A `1 × 1` grid with a 0 has answer 1.

**Why not DFS or DP.** DFS finds *a* path, not the shortest. A DP over rows and columns assumes moves only
go down or right; here the shortest path may need to go up or left around obstacles.

**Faster searches for a single target.** A* with the Chebyshev distance `max(|dr|, |dc|)` as heuristic
(admissible for 8-direction unit moves) or bidirectional BFS explore fewer cells; plain BFS is O(n²) and
sufficient for n ≤ 100.

## Approaches

### 1. BFS from the top-left corner over cells with value 0, moving in all eight directions

**Complexity.** O(n²) time and space.

<!-- code: bfs_eight_directions -->

## The general form

See the table in [problem 752](../0752-open-the-lock/README.md): BFS over positions.

- 1091 Shortest Path in Binary Matrix (8 directions).
- 1293 Shortest Path in a Grid with Obstacles Elimination (state includes a budget).
- 1926 Nearest Exit from Entrance in Maze, 490 / 505 The Maze.
- 542 01 Matrix, 994 Rotting Oranges (multi-source).
- 1631 Path With Minimum Effort (weighted: Dijkstra / binary search).

## Edge cases

- Start or end blocked.
- A single cell.
- No path.
- A path that must move away from the target first.

## Related problems

- 1293, 1926, 542 01 Matrix, 200.
