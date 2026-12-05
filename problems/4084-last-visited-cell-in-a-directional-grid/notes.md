## The task

Start at the top-left cell and keep moving in the direction written in the current cell. Stop when the next move would leave the grid or enter a cell
you already visited. Return the last cell you stood on.

## Background

**Just walk.** Mark cells as you visit them. Each cell is visited at most once, so the walk ends after at most `m · n` steps.

## Approaches

### 1. Follow the arrows from (0, 0), marking each cell as visited, and stop when the next step would leave the grid or reach a visited cell

**Complexity.** O(m · n).

<!-- code: walk_until_blocked -->

## The general form

*Following pointers until a repeat: walk with a visited set.*

- 4084 Last Visited Cell in a Directional Grid.
- 1368 Minimum Cost to Make at Least One Valid Path in a Grid.

## Edge cases

- The first move already fails (answer `[0, 0]`).

## Related problems

- 1368.
