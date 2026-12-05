## The task

Some cells of an `n × n` grid hold thieves. The *safeness* of a path from the top-left to the bottom-right corner is the
smallest distance (in steps) from any cell on it to the nearest thief. Return the largest possible safeness.

## Background

**Step 1: distance to the nearest thief.** Start a BFS from all thieves at the same time. Each cell gets its distance to the
closest one.

**Step 2: the safest path.** We want the path whose weakest cell is as strong as possible. Grow the path like Dijkstra, but
always take the reachable cell with the **largest** value first. A cell's value is the smallest distance seen on the way to
it. When the bottom-right corner comes out of the heap, its value is the answer.

## Approaches

### 1. A BFS from all thieves at once gives each cell's distance to the nearest thief; then find the path whose smallest distance is as large as possible, with a Dijkstra-like search that always grows from the safest cell

**Complexity.** O(n² log n).

<!-- code: bfs_then_dijkstra -->

## The general form

*"Make the weakest point of a path as strong as possible": a Dijkstra that always takes the strongest option (or binary
search plus BFS).*

- 2812 Find the Safest Path in a Grid.
- 1631 Path With Minimum Effort.
- 778 Swim in Rising Water.

## Edge cases

- A thief in a corner (safeness 0).

## Related problems

- 1631, 778.
