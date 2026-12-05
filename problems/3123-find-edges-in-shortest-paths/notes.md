## The task

For every edge, say whether it lies on at least one shortest path from node 0 to node `n − 1`.

## Background

**Measure from both ends.** Run Dijkstra from node 0 and from node `n − 1`. An edge `u – v` of length `w` is on a shortest path exactly when
going "start → u, the edge, v → end" (or the other direction) adds up to the shortest distance.

If node `n − 1` cannot be reached, every answer is false.

## Approaches

### 1. Run Dijkstra from node 0 and from node n - 1; an edge (u, v, w) is on some shortest path when dist0[u] + w + distEnd[v] (or the other way round) equals the shortest distance

**Complexity.** O((n + m) log m).

<!-- code: two_dijkstras -->

## The general form

*"Is this edge (or node) on a shortest path?": shortest distances from both ends, then check the sum.*

- 3123 Find Edges in Shortest Paths.
- 1976 Number of Ways to Arrive at Destination.

## Edge cases

- No path at all (all false).

## Related problems

- 1976.
