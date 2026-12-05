## The task

Insert a row of nodes with value `val` at depth `depth` of a binary tree (the root is at depth 1): every node
at depth `depth − 1` gets two new children; its old left subtree becomes the **left** subtree of the new left
child, and its old right subtree the **right** subtree of the new right child. For `depth = 1` a new root is
created with the old tree as its left subtree.

## Background

**Operate on the parents.** The new row is defined by what happens at depth `depth − 1`: stop one level above
the target and rewire each node there. Stopping *at* the target depth would be too late, because the parent's
pointers have to change.

**Reaching a given level** is the level-order skeleton (problem 102): advance the BFS frontier `depth − 2`
times from the root. Or carry the depth in a DFS and act when it equals `depth − 1`; the DFS returns there
without descending further, since nothing below changes shape.

**Both children are created even when a subtree is missing.** A node at depth `depth − 1` with no left child
still receives a new left child (with an empty left subtree). Skipping null children is the common mistake
(only *null parents* are skipped: positions where the tree has no node at depth `depth − 1`).

**The wiring is asymmetric on purpose:** old left under the new left's **left**, old right under the new
right's **right**, so that the original subtrees keep their sides.

**`depth = 1`** has no parent level and is handled before the traversal.

## Approaches

### 1. Breadth-first search down to depth - 1, then give every node there two new children

**Complexity.** O(n) time in the worst case, O(w) space for one level.

**Choose it when** asked this question.

<!-- code: bfs_to_parent_level -->

### 2. Depth-first search carrying the current depth

**Complexity.** O(n) time, O(h) recursion.

**Choose it when** recursion is preferred.

<!-- code: dfs_with_depth -->

## The general form

See the per-level table in [problem 513](../0513-find-bottom-left-tree-value/README.md). Modifying a tree at a
given level or position:

- 623 Add One Row to Tree.
- 116 / 117 Populating Next Right Pointers (link the nodes of each level).
- 701 Insert into a BST, 450 Delete Node in a BST (structure changes guided by keys).
- 919 Complete Binary Tree Inserter (insert at the first free position in level order).
- 2415 Reverse Odd Levels of Binary Tree.

## Edge cases

- `depth = 1` (a new root).
- A node at depth `depth − 1` with one or no child (new nodes are still added on both sides).
- `depth` one more than the tree's height (new leaves below the deepest level).

## Related problems

- 102 Binary Tree Level Order Traversal, 919 Complete Binary Tree Inserter, 116, 701.
