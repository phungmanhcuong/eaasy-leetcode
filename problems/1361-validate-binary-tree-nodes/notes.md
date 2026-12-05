## The task

Nodes `0 … n−1` each list a left child and a right child (−1 for none). Do these links form **exactly one**
valid binary tree?

## Background

**Three checks.**

1. **No node has two parents.** Count how many times each node appears as a child.
2. **Exactly one root.** Exactly one node never appears as a child. Zero roots means a cycle; two or more
   means several trees.
3. **Everything is connected to that root.** Walk down from the root and count the nodes you reach. If you
   reach fewer than `n`, the rest form a separate cycle (which checks 1 and 2 cannot see: in a cycle every
   node has exactly one parent).

All three are needed; examples 2, 3 and 7 each fail a different one.

**Related:** 261 (graph valid tree: n − 1 edges and connected), 684, 1559.

## Approaches

### 1. Every node may have at most one parent; exactly one node has none (the root); from the root all n nodes must be reachable

**Complexity.** O(n) time and space.

<!-- code: one_root_and_connected -->

## The general form

*Is it a tree? Count parents (or edges) and check that everything is connected.*

- 1361 Validate Binary Tree Nodes.
- 261 Graph Valid Tree.
- 684 Redundant Connection.

## Edge cases

- A node with two parents.
- A cycle (no root).
- A separate cycle next to a valid tree.
- The root is not node 0.

## Related problems

- 261, 684.
