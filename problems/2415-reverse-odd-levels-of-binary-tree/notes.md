## The task

The tree is perfect: every level is full. Reverse the order of the values on every odd level (level 1, 3, 5, …; the root is
level 0). Return the root.

## Background

**Work level by level.** Collect each level's nodes from left to right. On odd levels, reverse just the values: swap the
first with the last, the second with the second-to-last, and so on. The tree's shape does not change.

## Approaches

### 1. Go through the tree level by level; on odd levels, reverse the values by swapping the first node's value with the last's, the second with the second-to-last, and so on

**Complexity.** O(n).

<!-- code: swap_level_values -->

## The general form

See [problem 102](../0102-binary-tree-level-order-traversal/README.md): handle a tree one level at a time.

- 2415 Reverse Odd Levels of Binary Tree.
- 102 Binary Tree Level Order Traversal.

## Edge cases

- A single node (nothing changes).

## Related problems

- 102.
