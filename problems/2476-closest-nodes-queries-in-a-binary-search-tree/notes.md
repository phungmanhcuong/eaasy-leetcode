## The task

For each query `q` on a binary search tree, return `[largest value ≤ q, smallest value ≥ q]`, using −1 where there is none.

## Background

**The tree may be unbalanced,** so walking down it per query could be slow. Instead, list its values with an in-order walk
(that gives them sorted), then answer each query with binary search.

## Approaches

### 1. An in-order walk of a BST lists its values sorted; for each query, binary search gives the largest value at most q and the smallest value at least q

**Complexity.** O(n + q log n).

<!-- code: sorted_values -->

## The general form

See [problem 94](../0094-binary-tree-inorder-traversal/README.md): in-order turns a BST into a sorted list.

- 2476 Closest Nodes Queries in a Binary Search Tree.
- 94 Binary Tree Inorder Traversal.

## Edge cases

- A query below every value or above every value.
- A query equal to a value.

## Related problems

- 94.
