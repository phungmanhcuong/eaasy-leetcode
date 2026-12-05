## The task

Return the values of a binary tree level by level, alternating the direction: the first level left to right, the
second right to left, the third left to right, and so on.

## Background

**Separate the traversal from the presentation.** The zigzag is a property of the **output**, not of the walk.
Trying to make the traversal itself zigzag (pushing children in alternating order, juggling two stacks) is where
this problem gets hard for no reason. The clean plan:

1. walk the tree level by level, always left to right ([problem 102](../0102-binary-tree-level-order-traversal/README.md));
2. when writing a level out, write every other one in reverse.

"Reverse" can be done three ways, all equivalent: reverse the level's list afterwards, fill an array from the
back (index `size − 1 − k`), or append to the front of a deque.

This is a small instance of a principle that keeps code correct: **keep the mechanism plain and put the variation
in one place.**

## Approaches

### 1. Level order, write every other level from the back

**Complexity.** O(n) time, O(w) space.

**Choose it when** asked this question.

<!-- code: bfs_reverse -->

### 2. Depth-first, append or prepend by depth parity

A depth-first walk that knows each node's depth appends the value at even depths and prepends it at odd depths.
Prepending needs a structure with O(1) insertion at the front (a linked list or deque); with an array list each
prepend would shift the level and cost O(level size).

**Complexity.** O(n) time, O(h) stack.

**Choose it when** a recursive walk is preferred.

<!-- code: dfs_depth -->

## The general form

See the per-level table in problem 102. Variations of "level order with a twist on the output":

- 107 Level Order Traversal II: reverse the list of levels.
- 103 Zigzag: reverse alternate levels.
- 314 / 987 Vertical Order Traversal: group by column instead of by depth.
- 1609 Even Odd Tree: a different rule per level parity.
- 2415 Reverse Odd Levels of Binary Tree: here the **tree** must change, so values are swapped inside the level.

## Edge cases

- Empty tree; a single node.
- Levels with missing nodes: the order is by position in the level, reversed as a whole.

## Related problems

- 102 Binary Tree Level Order Traversal, 107 Level Order Traversal II, 199 Right Side View,
  2415 Reverse Odd Levels of Binary Tree.
