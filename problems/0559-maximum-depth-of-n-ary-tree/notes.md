## The task

Return the maximum depth of an N-ary tree: the number of nodes on the longest path from the root down to a
leaf.

## Background

Problem 104 (maximum depth of a binary tree) with a list of children.

**The recursive definition.** The depth of a tree is 1 (the root) plus the largest depth among its children's
subtrees; an empty tree has depth 0, and a node without children has depth 1 (the maximum over an empty set of
children counts as 0, which needs a default value where `max` of nothing is an error).

**Iteratively,** the depth is the number of levels: run a level-by-level BFS and count the rounds.

Both visit every node once. The recursion uses stack space proportional to the height, the BFS queue space
proportional to the width.

The pattern "combine the children's answers with max (or sum, or min), add the node's own contribution" is the
postorder skeleton behind height, size, diameter (543 / 1522) and most tree DPs; for N-ary trees the "combine"
step is a loop over `children`.

## Approaches

### 1. 1 + the largest depth among the children

**Complexity.** O(n) time, O(h) recursion stack.

**Choose it when** asked this question.

<!-- code: recursive_max -->

### 2. Breadth-first search counting the levels

**Complexity.** O(n) time, O(w) space.

**Choose it when** the tree may be very deep.

<!-- code: bfs_count_levels -->

## The general form

See [problem 429](../0429-n-ary-tree-level-order-traversal/README.md) for the N-ary traversal family and
problem 104 for the binary version.

## Edge cases

- The empty tree (0).
- A single node (1).
- A leaf: no children, so the maximum over the children must default to 0.

## Related problems

- 104 Maximum Depth of Binary Tree, 429 N-ary Tree Level Order Traversal, 1522 Diameter of N-Ary Tree, 111.
