## The task

Return the values of a binary tree level by level from the **bottom** level up to the root; inside each level
from left to right.

## Background

A breadth-first search cannot start at the bottom: the leaves are not known until the tree has been walked, and
they are not all on one level. So the walk goes top-down as in
[problem 102](../0102-binary-tree-level-order-traversal/README.md) and the **output** is turned around.

This is the same principle as in problem 103 (zigzag): keep the traversal plain and adjust the presentation.
Three ways to "turn around", from best to worst:

| Method | Cost |
|---|---|
| collect top-down, reverse the list of levels once | O(number of levels) |
| insert every level at the front of a linked list / deque | O(1) per level |
| insert every level at the front of an array list | O(levels) per insert, O(levels²) in total |

The third is the trap: `list.add(0, x)` / `list.insert(0, x)` shifts everything already stored.

Note what is reversed: the **order of the levels**, not the values inside a level.

## Approaches

### 1. Level order, then reverse the list of levels

**Complexity.** O(n) time, O(w) space besides the output.

**Choose it when** asked this question.

<!-- code: bfs_reverse -->

### 2. Depth-first with the depth, then reverse

**Complexity.** O(n) time, O(h) stack.

**Choose it when** a recursive walk is preferred. (Without the final reversal one would need the height in
advance to index levels from the bottom.)

<!-- code: dfs_depth -->

## The general form

See the per-level table in problem 102.

## Edge cases

- Empty tree; one node.
- Leaves on different levels: the bottom level holds only the deepest ones.

## Related problems

- 102 Binary Tree Level Order Traversal, 103 Zigzag Level Order Traversal, 637 Average of Levels in Binary Tree.
