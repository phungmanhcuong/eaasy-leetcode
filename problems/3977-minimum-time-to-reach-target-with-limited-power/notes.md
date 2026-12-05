## The task

A signal starts at `source` with some power. Leaving node `u` needs at least `cost[u]` power and uses it up. Return the fastest time to reach
`target`, and among the fastest ways, the most power left (or `[-1, -1]`).

## Background

**Power is part of the state.** Whether an edge can be used depends on the power left, which is at most 1000. So the states are (node, power left):
at most about a million.

**Dijkstra with a tie-break.** Order the heap by time, and on equal times by more power first. The first time the target comes out of the heap, its
time is the smallest, and its power is the largest among paths with that time. If `source = target`, the answer is `[0, power]`.

## Approaches

### 1. Use states (node, power left); leaving u needs and spends cost[u]; run Dijkstra ordered by (time, then more power first), and the first time the target comes out of the heap gives both answers

**Complexity.** O(P · (n + m) · log(P · n)), with `P` the starting power.

<!-- code: time_then_power -->

## The general form

*Shortest path with a resource that runs down: add the resource to the state, and break ties on it in the heap.*

- 3977 Minimum Time to Reach Target With Limited Power.
- 1928 Minimum Cost to Reach Destination in Time.

## Edge cases

- `source = target` (no move: `[0, power]`).
- Not enough power to leave the start (−1 unless already there).

## Related problems

- 1928, 787.
