## The task

A *complete* binary tree has every level full except possibly the last, which is filled from the left. Design
a structure initialised with such a tree: `insert(val)` adds a node keeping the tree complete and returns the
**parent's value**; `get_root()` returns the root.

## Background

**Where does the next node go?** In a complete tree the nodes are filled in **level order**. The next free
position is the first missing child of the earliest node (in level order) that does not yet have two children.

**Approach 1: a queue of parents with room.** During construction, a BFS collects the nodes with fewer than
two children, in level order. For an insertion:

- the **front** of the queue is the parent; attach the new node as its left child if that is free, otherwise
  as its right child and remove the parent from the queue (it is complete now);
- append the new node to the **back** of the queue (it will receive children after everyone before it).

O(1) per insertion; the queue is the frontier of the tree.

**Approach 2: heap indexing.** Number the nodes in level order from 0. Then

```text
parent(i) = (i − 1) / 2          left child = 2i + 1 (odd index)          right child = 2i + 2 (even index)
```

Keep **all** nodes in an array in that order. The new node gets index `size`; its parent is at
`(size − 1) / 2`, and the parity of the index tells left from right. This is exactly how a binary heap lives
in an array, and it gives random access to every node, not just the frontier.

**Without extra storage.** The position can also be found in O(log² n) per insertion by counting nodes (222:
compare the leftmost depths of the two subtrees to decide which side is full), or in O(log n) by following the
binary digits of `size + 1` from the root. The stored structures trade memory for O(1) time.

## Approaches

### 1. Keep, in level order, the nodes that still lack a child; the front of the queue is the next parent

**Complexity.** O(n) to initialise, O(1) per insertion, O(n) space.

**Choose it when** asked this question.

<!-- code: queue_of_open_parents -->

### 2. Store the nodes in a list in level order; the parent of the node at index i is at (i - 1) / 2

**Complexity.** The same.

**Choose it when** the heap numbering should be shown.

<!-- code: array_heap_indexing -->

## The general form

*Complete binary trees and level-order positions:*

- 919 Complete Binary Tree Inserter.
- 222 Count Complete Tree Nodes, 958 Check Completeness of a Binary Tree.
- 662 Maximum Width of Binary Tree (heap indices).
- 1261 Find Elements in a Contaminated Binary Tree (values follow the heap formula).
- 703, 215 (the binary heap built on the same indexing).

## Edge cases

- A tree of one node.
- A full last level (the next node starts a new level under the leftmost leaf).
- A last level half filled (the next parent already has a left child).
- `get_root` without any insertion.

## Related problems

- 222 Count Complete Tree Nodes, 958 Check Completeness of a Binary Tree, 662.
