## The task

Each directed edge `[u, v, start, end]` can be used only at a time `t` with `start ≤ t ≤ end`, and the trip takes 1 time unit. You may wait at any
node. Starting at node 0 at time 0, return the earliest time to reach node `n − 1`, or −1.

## Background

**Earlier is never worse.** Arriving earlier at a node allows everything arriving later allows (you can always wait). So Dijkstra on arrival time
works.

**Using an edge.** From a node reached at time `t`, leave at `max(t, start)`. If that is after `end`, the edge is closed for good.

## Approaches

### 1. Dijkstra on arrival time; at a node reached at time t, an edge open during [start, end] can be taken at max(t, start) if that is not after end, arriving one unit later (waiting is allowed)

**Complexity.** O(E log V).

<!-- code: earliest_arrival -->

## The general form

*Shortest time with waiting and time windows: Dijkstra where an edge's cost depends on when you arrive.*

- 3604 Minimum Time to Reach Destination in Directed Graph.
- 2577 Minimum Time to Visit a Cell In a Grid.

## Edge cases

- One node (0).
- The edge closes before you arrive.

## Related problems

- 2577.
