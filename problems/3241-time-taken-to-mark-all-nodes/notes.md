## The task

In a tree, node `i` gets marked at time 0 for some start node. After that, an odd node gets marked 1 second after a neighbour is marked, and
an even node 2 seconds after. For every start node, return when the last node gets marked.

## Background

**Weighted longest path.** Moving into node `v` costs 1 (odd `v`) or 2 (even `v`). The finishing time from a start is the longest such
weighted path from it.

**Rerooting.**

1. From the leaves up: for each node, the longest path going **down**, and the second longest through a different child.
2. From the root down: for each node, the longest path that first goes **up** to its parent. That is the parent's cost plus the parent's best
   path that does not come back through this node (its up path, or its best down path through another child).

The answer for each node is the larger of its down and up paths.

## Approaches

### 1. Stepping into a node costs 1 if it is odd and 2 if it is even; the time from a start is the longest weighted path from it; compute the longest path down from every node, then pass the best path from above down to each child, using each node's two best child paths

**Complexity.** O(n).

<!-- code: reroot_weights -->

## The general form

See [problem 2858](../2858-minimum-edge-reversals-so-every-node-is-reachable/README.md): "the answer for every start node": rerooting
with the two best child values.

- 3241 Time Taken to Mark All Nodes.
- 310 Minimum Height Trees.

## Edge cases

- Two nodes.

## Related problems

- 2858, 310.
