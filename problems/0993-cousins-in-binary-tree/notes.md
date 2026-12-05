## The task

In a binary tree with unique values, two nodes are *cousins* if they are at the **same depth** but have
**different parents**. Decide whether the nodes with values `x` and `y` are cousins.

## Background

**Record two facts per target: depth and parent.** Any traversal that passes the depth and the parent down
(DFS with arguments, or BFS level by level) finds them:

```text
cousins  ⇔  depth(x) == depth(y)  and  parent(x) ≠ parent(y)
```

**BFS variant with early exit.** Process one level at a time; if exactly one of the two values appears in a
level, the answer is false; if both appear, check that they are not children of the same node.

**Details.** The root has no parent (use a sentinel); siblings share a parent and are not cousins.

**Follow-up: 2641 (cousins in binary tree II)** replaces each value by the sum of its cousins: level sum
minus the sum of the node's own sibling group, computed in a level-order pass over parents.

## Approaches

### 1. Traverse the tree recording depth and parent of the two values; cousins have equal depth and different parents

**Complexity.** O(n) time, O(n) space.

<!-- code: depth_and_parent -->

## The general form

*Annotate nodes with depth / parent during a traversal:*

- 993 Cousins in Binary Tree.
- 2641 Cousins in Binary Tree II.
- 863 All Nodes Distance K in Binary Tree (parent pointers as extra edges).
- 236 Lowest Common Ancestor of a Binary Tree.
- 102 Binary Tree Level Order Traversal.

## Edge cases

- Siblings (same parent: false).
- Different depths.
- One of the values is the root.

## Related problems

- 2641, 102 Binary Tree Level Order Traversal, 236.
