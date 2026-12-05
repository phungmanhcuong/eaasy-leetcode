## The task

In a maze of open cells `.` and walls `+`, return the fewest steps from the entrance to an *exit*: an open cell on
the border that is not the entrance itself. Return −1 if there is none.

## Background

**BFS gives the fewest steps.** Start at the entrance and spread out one step at a time; the first open border cell
reached is the nearest exit. Marking the entrance as visited at the start makes sure it is never counted as an exit.

## Approaches

### 1. BFS from the entrance; the first border cell reached (other than the entrance) is the nearest exit

**Complexity.** O(m · n).

<!-- code: bfs_to_border -->

## The general form

*Fewest steps in a grid: BFS.*

- 1926 Nearest Exit from Entrance in Maze.
- 1091 Shortest Path in Binary Matrix.

## Edge cases

- The entrance on the border (it does not count).
- No exit (−1).

## Related problems

- 1091.
