## The task

Cities 0 to `n − 1` have one-way roads `i → i + 1`. Each query adds a one-way road `u → v`. After each query, return the shortest distance
from city 0 to city `n − 1`.

## Background

**Small enough to recompute.** With at most 500 cities and 500 queries, run a BFS after every query. For the big version, see
[problem 3244](../3244-shortest-distance-after-road-addition-queries-ii/README.md).

## Approaches

### 1. The graph is small, so after adding each new road run a BFS from city 0 and record the distance to city n - 1

**Complexity.** O(q · (n + q)).

<!-- code: bfs_each_time -->

## The general form

*Small graph, changing edges: just rerun the BFS.*

- 3243 Shortest Distance After Road Addition Queries I.
- 3244 Shortest Distance After Road Addition Queries II.

## Edge cases

- A new road that does not help.

## Related problems

- 3244.
