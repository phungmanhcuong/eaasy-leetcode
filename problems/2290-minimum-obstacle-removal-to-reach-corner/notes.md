## The task

A grid has empty cells (0) and obstacles (1). Move up, down, left or right from the top-left to the bottom-right. Return
the fewest obstacles you must remove.

## Background

**A shortest path where each step costs 0 or 1.** Stepping into an empty cell is free; stepping into an obstacle costs 1.

**0-1 BFS.** A plain queue would mix costs up. Use a double-ended queue: put free moves at the **front** and costly moves
at the **back**. Then cells come out in order of cost, like Dijkstra's algorithm but without a heap.

## Approaches

### 1. Moving into an empty cell costs 0 and into an obstacle costs 1; a BFS with a double-ended queue (cost-0 moves to the front, cost-1 moves to the back) finds the cheapest path

**Complexity.** O(m · n).

<!-- code: zero_one_bfs -->

## The general form

See [problem 1368](../1368-minimum-cost-to-make-at-least-one-valid-path-in-a-grid/README.md): shortest paths with step
costs of only 0 and 1: 0-1 BFS with a deque.

- 2290 Minimum Obstacle Removal to Reach Corner.
- 1368 Minimum Cost to Make at Least One Valid Path in a Grid.

## Edge cases

- One cell (0).

## Related problems

- 1368.
