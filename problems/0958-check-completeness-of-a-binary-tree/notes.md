## The task

Decide whether a binary tree is **complete**: every level is full except possibly the last, and the last
level's nodes are as far left as possible.

## Background

**Characterisation by level order.** Write the tree in level order **including the missing children** of
existing nodes. The tree is complete iff no real node appears **after** a missing position:

```text
complete:      1 2 3 4 5 6 · · · · · ·
not complete:  1 2 3 4 5 · 7                 a node after a gap
```

**BFS with nulls.** Enqueue children even when they are null. On dequeuing a null, set a flag; on dequeuing a
node while the flag is set, fail.

**Characterisation by heap indices.** Number the root 1 and the children of `i` as `2i` and `2i + 1`. In a
complete tree with `n` nodes the indices are exactly `1 … n`. Since indices are distinct, it suffices that
the **largest index equals the node count**. (In a deep, sparse tree the indices grow exponentially: cap or
use big integers; here at most 100 nodes.)

**Related structure facts.** A complete tree is what an array-backed binary heap represents (see 919 for
insertion); its node count can be found in O(log² n) (222).

## Approaches

### 1. Level order including missing children: once a gap is seen, no further node may appear

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: bfs_until_gap -->

### 2. Number the nodes like a heap (children 2i and 2i + 1); the tree is complete iff the largest index equals the node count

**Complexity.** O(n) time and space.

<!-- code: heap_indices -->

## The general form

See [problem 919](../0919-complete-binary-tree-inserter/README.md): complete trees and level-order positions.

- 958 Check Completeness of a Binary Tree.
- 919 Complete Binary Tree Inserter, 222 Count Complete Tree Nodes.
- 662 Maximum Width of Binary Tree (heap indices per level).
- 102 Binary Tree Level Order Traversal.

## Edge cases

- A right child without a left sibling.
- A deeper level below a level that is not full.
- A hole inside the last level.
- A single node.

## Related problems

- 919, 222 Count Complete Tree Nodes, 662 Maximum Width of Binary Tree.
