## The task

Return the level order traversal of an **N-ary tree** (each node has a list of children): one list of values
per level, top to bottom, left to right.

## Background

Problem 102 (binary tree level order) with a list of children in place of `left` and `right`. Nothing else
changes.

**BFS level by level.** The queue holds one level at a time; the number of nodes in it at the start of a round
is the size of that level. Remove exactly that many, record their values, and add **all their children**:
they form the next level, already in left-to-right order.

**DFS with a depth parameter.** A preorder traversal that passes the depth down and appends each value to
`result[depth]` produces the same lists, because preorder visits the nodes of any one level from left to right.

**Binary versus N-ary.** Every traversal generalises by replacing "visit left, visit right" with "for each
child": preorder (589), postorder (590), depth (559), level order (429). Only **inorder** has no natural N-ary
counterpart (it relies on having exactly two sides).

**The serialisation used by LeetCode** for N-ary trees is level order with a `null` after each node's group of
children: `[1, null, 3, 2, 4, null, 5, 6]` means root 1 with children 3, 2, 4, and node 3 with children 5, 6.

## Approaches

### 1. Breadth-first search, one level per round

**Complexity.** O(n) time, O(w) space for the widest level.

**Choose it when** asked this question.

<!-- code: bfs_levels -->

### 2. Depth-first search appending each value to the list of its depth

**Complexity.** O(n) time, O(h) space besides the output.

**Choose it when** recursion is preferred.

<!-- code: dfs_with_depth -->

## The general form

See the per-level table in [problem 513](../0513-find-bottom-left-tree-value/README.md). N-ary versions of the
binary-tree traversals: 429 (levels), 559 (depth), 589 (preorder), 590 (postorder), 1522 (diameter), 428
(serialise).

## Edge cases

- The empty tree.
- A single node.
- Nodes with many children; a chain.

## Related problems

- 102 Binary Tree Level Order Traversal, 589 N-ary Tree Preorder Traversal, 590, 559 Maximum Depth of N-ary Tree.
