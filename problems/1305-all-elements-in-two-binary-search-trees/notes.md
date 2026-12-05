## The task

Return all the values of two binary search trees in one sorted list.

## Background

**An inorder walk of a BST lists its values in sorted order** (left subtree, node, right subtree). So each
tree gives a sorted list for free.

**Merge two sorted lists** like the merge step of merge sort: compare the two front elements and take the
smaller. O(m + n).

**Simpler but slower:** collect everything and sort: O((m + n) log(m + n)).

**Related:** 88 (merge sorted array), 21 (merge two sorted lists), 94 (inorder traversal), 173 (BST
iterator, which could merge lazily).

## Approaches

### 1. An inorder walk of a BST gives its values sorted; merge the two sorted lists

**Complexity.** O(m + n) time and space.

<!-- code: inorder_then_merge -->

## The general form

*Sorted data from BSTs (inorder) combined like sorted lists.*

- 1305 All Elements in Two Binary Search Trees.
- 21 Merge Two Sorted Lists, 88 Merge Sorted Array.
- 94 Binary Tree Inorder Traversal.

## Edge cases

- One or both trees empty.
- Equal values in both trees.

## Related problems

- 21, 88, 94.
