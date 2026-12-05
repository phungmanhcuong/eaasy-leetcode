## The task

A weighted tree is rooted at node 1. Queries either change the weight of an edge, or ask for the distance from the root to a node.

## Background

**One edge change moves a whole subtree.** If the edge above node `c` changes by `delta`, the root distance of every node in `c`'s subtree changes
by `delta`, and nothing else changes.

**Subtrees as ranges.** Number the nodes in DFS order. Each subtree then gets numbers in one block `[in[c], out[c]]`.

**Range add, point read.** A Fenwick tree over the differences does both in O(log n): add `delta` at `in[c]` and `−delta` at `out[c] + 1`; a node's
distance is the prefix sum at its own number.

## Approaches

### 1. Number the nodes in DFS order so each subtree is one range; changing the weight of the edge above node c changes the root distance of every node in c's subtree by the same amount, which is a range add on a Fenwick tree; a distance query is a point read

**Complexity.** O((n + q) log n).

<!-- code: subtree_range_add -->

## The general form

*Updates on a node's subtree: an Euler tour turns subtrees into ranges, then a range structure does the rest.*

- 3515 Shortest Path in a Weighted Tree.
- 2322 Minimum Score After Removals on a Tree.

## Edge cases

- A query for the root (0).
- A deep chain (the DFS uses its own stack).

## Related problems

- 2322.
