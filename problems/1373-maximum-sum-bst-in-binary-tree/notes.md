## The task

Among all subtrees that are binary search trees (BSTs), return the largest sum of node values. (Values can be
negative; an empty subtree counts with sum 0.)

## Background

**A node's subtree is a BST exactly when:**

- its left subtree is a BST and its right subtree is a BST, and
- every left value is smaller than the node, and every right value is larger: `max(left) < node < min(right)`.

**So each subtree reports four facts to its parent:** is it a BST, its smallest value, its largest value, and
its sum. Children first, then the parent (post-order). An empty subtree is a BST with "min = +∞, max = −∞",
so it never blocks its parent.

Whenever a subtree is a BST, compare its sum with the best so far.

**Strictly smaller / larger.** Equal values break the BST rule here (example 7).

**Related:** 98 (validate BST), 333 (largest BST subtree by size), 1123.

## Approaches

### 1. Each subtree reports whether it is a BST, its min, its max and its sum; a node forms a BST when both children do and the values fit

**Complexity.** O(n) time, O(height) space.

<!-- code: subtree_info -->

## The general form

*Bottom-up tree computations that return several values per subtree.*

- 1373 Maximum Sum BST in Binary Tree.
- 333 Largest BST Subtree.
- 98 Validate Binary Search Tree.

## Edge cases

- All values negative (0: take an empty subtree).
- The whole tree is a BST.
- Equal values (not a BST).

## Related problems

- 333, 98.
