## The task

A grid starts as all land. On day `i`, cell `cells[i]` floods. Return the last day on which you can still walk on
land from the top row to the bottom row (up, down, left, right).

## Background

**More water never helps.** If you can cross on day `d`, you can cross on every earlier day. So binary search the
day.

**Checking one day:** flood the first `d` cells, then BFS from every land cell in the top row and see whether the
bottom row is reached.

**Another way:** go backwards in time, turning water into land, and use union-find with two virtual nodes (top and
bottom); the first day they connect is the answer.

## Approaches

### 1. If you can cross on day d, you can cross on every earlier day; binary search the day and check with a BFS from the top row over land

**Complexity.** O(row · col · log(row · col)).

<!-- code: search_day_bfs -->

## The general form

*"The last moment something still works", where it only gets harder over time: binary search the moment.*

- 1970 Last Day Where You Can Still Cross.
- 1631 Path With Minimum Effort.
- 778 Swim in Rising Water.

## Edge cases

- A whole row flooded early.

## Related problems

- 1631, 778.
