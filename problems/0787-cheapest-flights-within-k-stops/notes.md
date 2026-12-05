## The task

Find the cheapest price from `src` to `dst` in a directed graph of flights, using **at most `k` stops** (at
most `k + 1` flights). Return −1 if there is no such route.

## Background

**Plain Dijkstra is wrong here.** Dijkstra finalises each city at its cheapest cost. But the cheapest way to an
intermediate city may use too many flights, while a more expensive way with fewer flights is the one that can
still be continued (fifth test: city 1 is reached for 4 with two flights or for 5 with one). The budget of
flights is a **second dimension** of the state.

**Bellman-Ford fits exactly.** Its invariant is: *after round `i`, `cost[v]` is the cheapest price using at
most `i` edges.* Run `k + 1` rounds and read `cost[dst]`.

The one subtlety: within a round, relaxations must read the values of the **previous** round. Updating in
place would let a single round chain several flights (`0 → 1 → 2` in one pass) and break the "at most `i`
edges" meaning. Hence the copy per round. (Standard shortest-path Bellman-Ford does not need the copy because
extra progress is harmless there.)

**The DP view.** `cost[i][v] = min(cost[i−1][v], min over flights (u, v, w) of cost[i−1][u] + w)`: a table
over (flights used, city) with only the last row kept.

**Dijkstra on the expanded state.** Use states `(cost, city, flights used)` in a min-heap. A city may be
expanded several times, but only when it is reached with **fewer flights** than at every previous expansion
(a more expensive arrival is useful only if it has more flights left). The first time `dst` is popped, its cost
is the answer.

**BFS by levels** (level = number of flights) with a per-level best-price array is the third common
formulation, equivalent to the Bellman-Ford rounds restricted to the frontier.

## Approaches

### 1. k + 1 rounds of Bellman-Ford, each round relaxing from a copy of the previous round

**Complexity.** O(k·E) time, O(V) space.

**Choose it when** asked this question.

<!-- code: bellman_ford_rounds -->

### 2. Dijkstra over (cost, city, flights used), revisiting a city only with fewer flights

**Complexity.** Each city is expanded at most `k + 1` times.

**Choose it when** the graph is large and the answer is usually found early.

<!-- code: dijkstra_with_stops -->

## The general form

*Shortest path with a limited resource: add the resource to the state.*

| Problem | Extra dimension |
|---|---|
| 787 Cheapest Flights Within K Stops | flights used |
| 1293 Shortest Path in a Grid with Obstacles Elimination | eliminations left |
| 1928 Minimum Cost to Reach Destination in Time | time spent |
| 2093 Minimum Cost to Reach City With Discounts | discounts used |
| 864 Shortest Path to Get All Keys | set of keys held |
| 743 Network Delay Time | (none: plain Dijkstra) |

## Edge cases

- `k = 0` (direct flights only).
- A cheaper route that needs too many flights.
- The destination unreachable, or reachable only beyond the limit.
- More stops allowed than any shortest route needs.

## Related problems

- 743 Network Delay Time, 1293, 1928 Minimum Cost to Reach Destination in Time, 2093.
