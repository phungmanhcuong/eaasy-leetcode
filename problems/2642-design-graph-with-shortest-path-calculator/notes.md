## The task

Design a directed weighted graph that supports adding an edge and asking for the shortest path cost between two nodes (or
−1).

## Background

**Few nodes, few queries.** With at most 100 nodes and 100 queries, running Dijkstra for each question is fast enough.
Stop as soon as the target node leaves the heap: its distance is final at that moment.

## Approaches

### 1. Keep the edges in adjacency lists; addEdge appends; shortestPath runs Dijkstra from node1 and stops as soon as node2 is taken from the heap

**Complexity.** O(E log n) per query.

<!-- code: dijkstra_on_demand -->

## The general form

See [problem 743](../0743-network-delay-time/README.md): Dijkstra on demand; with many queries and few nodes,
Floyd–Warshall plus updates also works.

- 2642 Design Graph With Shortest Path Calculator.
- 743 Network Delay Time.

## Edge cases

- No path (−1).
- A query from a node to itself (0).

## Related problems

- 743.
