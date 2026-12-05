## The task

A tree with root 0 has a letter on each node. For every node, count the nodes in its subtree (itself
included) that have the **same letter** as the node.

## Background

**Each subtree reports 26 counts**, one per letter. A node's counts are its children's counts added together,
plus one for its own letter. The answer for the node is the count of its own letter.

**Children before parents.** Find each node's parent with a walk from the root (the edges are not given
parent-first), then process the nodes in reverse walk order so every child is done before its parent. This
also avoids deep recursion on a long chain.

**Related:** 1443 (apples in a tree), 2246, 508.

## Approaches

### 1. Each subtree reports a count of every letter; a node adds its children's counts to its own; the answer is the count of the node's own letter

**Complexity.** O(26 · n) time and space.

<!-- code: post_order_counts -->

## The general form

*Subtree questions: compute a summary for each subtree from its children (post-order).*

- 1519 Number of Nodes in the Sub-Tree With the Same Label.
- 508 Most Frequent Subtree Sum.
- 1443 Minimum Time to Collect All Apples in a Tree.

## Edge cases

- All the same letter.
- Edges listed child first.

## Related problems

- 508, 1443.
