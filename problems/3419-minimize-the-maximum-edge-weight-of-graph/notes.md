## The task

In a directed graph, remove edges so that every node can still reach node 0 and every node has at most `threshold` outgoing edges. Make the
heaviest remaining edge as light as possible and return its weight, or −1.

## Background

**The limit does not matter.** If every node can reach 0, keep for each node just the first edge of one path to 0. Those edges form a tree
pointing to 0, and every node has one outgoing edge. Since `threshold ≥ 1`, that always fits.

**Minimax paths.** Now each node only needs some path to 0 whose heaviest edge is as light as possible. Reverse the edges and run Dijkstra from
node 0, where a path's cost is the largest edge on it (not the sum). The answer is the largest cost over all nodes.

## Approaches

### 1. Every node needs only one outgoing edge (a tree pointing to node 0), so the out-degree limit never matters; reverse the edges and run Dijkstra from node 0 where a path's cost is its heaviest edge; the answer is the largest of these costs

**Complexity.** O(E log V).

<!-- code: bottleneck_dijkstra -->

## The general form

*"Make the heaviest used edge as light as possible": Dijkstra with max instead of sum (or binary search the limit).*

- 3419 Minimize the Maximum Edge Weight of Graph.
- 1631 Path With Minimum Effort.

## Edge cases

- A node that cannot reach 0 (−1).

## Related problems

- 1631.
