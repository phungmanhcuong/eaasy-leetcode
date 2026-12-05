## The task

Turn a binary search tree into a **balanced** one with the same values. (Balanced: at every node, the heights
of the two subtrees differ by at most 1.) Any balanced answer is accepted.

## Background

**Step 1: read the values in sorted order.** An inorder walk of a BST (left, node, right) lists its values
from smallest to largest.

**Step 2: rebuild from the middle.** Make the **middle** value the root; build the left subtree from the
values before it and the right subtree from the values after it, the same way. Each side gets half of the
values, so the heights stay balanced. This is problem 108 (sorted array to BST).

**Checking.** Several balanced trees are possible: the tests check that the result is a BST, that it is
balanced, and that it holds the same values.

**Related:** 108, 109, 94, 1305.

## Approaches

### 1. Read the values in sorted order (inorder), then build a balanced tree by choosing the middle as the root, recursively

**Complexity.** O(n) time and space.

<!-- code: inorder_rebuild -->

## The general form

*Rebuild a tree from sorted values: the middle value becomes the root.*

- 1382 Balance a Binary Search Tree.
- 108 Convert Sorted Array to Binary Search Tree.
- 109 Convert Sorted List to Binary Search Tree.

## Edge cases

- Already balanced.
- A long chain to either side.
- A single node.

## Related problems

- 108, 109.
