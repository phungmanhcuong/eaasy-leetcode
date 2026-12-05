## The task

Return the length of the shortest cycle in an undirected graph, or −1.

## Background

**BFS from each node.** During a BFS from `s`, an edge to an already visited node (other than the parent) closes a cycle
through `s`'s search tree, of length at most `dist[u] + dist[v] + 1`. Starting from a node on the shortest cycle gives
exactly its length, so the smallest value over all starts is the answer.

With at most 1,000 nodes and edges, that is fast enough.

## Approaches

### 1. BFS from every node; meeting an already visited node through a non-tree edge closes a cycle of length dist[u] + dist[v] + 1; the smallest over all starts is the answer

**Complexity.** O(n · (n + E)).

<!-- code: bfs_each_start -->

## The general form

*Shortest cycle (girth): BFS from every node, look for edges that close a loop.*

- 2608 Shortest Cycle in a Graph.
- 2360 Longest Cycle in a Graph.

## Edge cases

- No cycle (−1).

## Related problems

- 2360.
