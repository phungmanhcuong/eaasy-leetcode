## The task

Return the sum of the values of the **deepest** leaves of a binary tree.

## Background

**Level by level.** Walk the tree one level at a time (BFS). When there is no next level, the current level
is the deepest: add up its values.

**Depth-first alternative.** Pass the depth down; keep the largest depth seen and the sum of values at that
depth (reset the sum when a deeper node appears).

**Related level problems:** 1161 (level with the largest sum), 102, 199, 513 (bottom-left value).

## Approaches

### 1. BFS level by level; the sum of the last level processed is the answer

**Complexity.** O(n) time, O(width) space.

<!-- code: bfs_last_level -->

## The general form

See [problem 1161](../1161-maximum-level-sum-of-a-binary-tree/README.md): one value per level.

- 1302 Deepest Leaves Sum.
- 1161 Maximum Level Sum of a Binary Tree.
- 513 Find Bottom Left Tree Value.

## Edge cases

- A single node.
- A chain (one deepest leaf).

## Related problems

- 1161, 513, 102.
