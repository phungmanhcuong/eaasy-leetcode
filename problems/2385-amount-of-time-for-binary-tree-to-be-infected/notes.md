## The task

An infection starts at the node with value `start`. Each minute it spreads to every uninfected node next to an infected
one (parent or child). Return the minutes until the whole tree is infected.

## Background

**It spreads upwards too,** so the tree is really an undirected graph. Build the neighbour lists, then BFS from the start:
each BFS level is one minute, and the answer is the number of levels minus one.

## Approaches

### 1. Infection spreads to parents as well as children, so turn the tree into an undirected graph; the answer is the largest BFS distance from the start node

**Complexity.** O(n).

<!-- code: bfs_from_start -->

## The general form

See [problem 863](../0863-all-nodes-distance-k-in-binary-tree/README.md): distances from a node inside a tree: add parent
links, then BFS.

- 2385 Amount of Time for Binary Tree to Be Infected.
- 863 All Nodes Distance K in Binary Tree.

## Edge cases

- One node (0).
- The start is a leaf.

## Related problems

- 863.
