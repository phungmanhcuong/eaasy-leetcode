## The task

Rooms form a grid. You start in the top-left room at time 0. You may start moving into room `(i, j)` only at time `moveTime[i][j]` or
later, and each move takes 1 second. Return the earliest time you can reach the bottom-right room.

## Background

**Dijkstra with waiting.** Arriving earlier is never worse, so the usual shortest-path search works. The only change: to step into a room,
first wait until its time comes. So the arrival time is `max(now, moveTime) + 1`.

## Approaches

### 1. Dijkstra on the grid: you can step into a room only once its time has come, so the arrival time is max(now, moveTime) + 1

**Complexity.** O(mn log(mn)).

<!-- code: dijkstra_wait -->

## The general form

*Shortest time with opening times: Dijkstra where each step waits until it is allowed.*

- 3341 Find Minimum Time to Reach Last Room I.
- 3342 Find Minimum Time to Reach Last Room II.

## Edge cases

- No waiting at all.

## Related problems

- 3342.
