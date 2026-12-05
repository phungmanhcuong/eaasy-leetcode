## The task

Walk from the top-left to the bottom-right cell of a grid. Each unsafe cell (value 1) you stand on costs 1 health, the start cell included.
Can you arrive with at least 1 health?

## Background

**Cheapest path with costs 0 and 1.** A 0-1 BFS finds it: a deque where free steps go to the front and costly steps to the back, so cells come
out in order of cost. Then check `health − cost ≥ 1`.

## Approaches

### 1. Stepping onto an unsafe cell costs 1, a safe cell costs 0; a 0-1 BFS (a deque: cost-0 steps to the front, cost-1 steps to the back) finds the cheapest path; you survive if health minus that cost is at least 1

**Complexity.** O(m · n).

<!-- code: cheapest_path -->

## The general form

*Shortest path where every step costs 0 or 1: 0-1 BFS with a deque.*

- 3286 Find a Safe Walk Through a Grid.
- 1368 Minimum Cost to Make at Least One Valid Path in a Grid.

## Edge cases

- The start cell is unsafe.

## Related problems

- 1368.
