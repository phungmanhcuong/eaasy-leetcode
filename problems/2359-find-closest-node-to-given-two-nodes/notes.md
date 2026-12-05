## The task

Each node has at most one outgoing edge (`edges[i] = −1` means none). Find a node reachable from both `node1` and
`node2` that minimises the larger of the two distances. Return the smallest such index, or −1.

## Background

**One edge out means the path is a single walk.** From a start node there is only one way to go, so walking along the
edges gives the distance to every reachable node. Stop at a dead end or when a node repeats (a loop).

**Combine.** Walk from both nodes, then check every node reached by both.

## Approaches

### 1. Each node has at most one outgoing edge, so the path from a node is a simple walk: record the distance to every node from node1, then from node2; pick the node with the smallest larger distance (smallest index on ties)

**Complexity.** O(n).

<!-- code: two_walks -->

## The general form

*Graphs with one edge out per node: follow the edges; watch for loops.*

- 2359 Find Closest Node to Given Two Nodes.
- 2360 Longest Cycle in a Graph.

## Edge cases

- No common node (−1).
- Both starts on the same loop.

## Related problems

- 2360.
