## The task

Standing on the right side of a binary tree, return the values of the nodes you can see, from top to bottom.

## Background

**Restate the picture as a definition.** From the right, exactly one node per depth is visible: **the rightmost
node of each level**. That is all the geometry there is.

**The tempting wrong answer** is "follow the right pointers from the root". It fails as soon as the right side
is shorter than the left: in `[1, 2, 3, 4]` the node 4 hangs under the *left* child, and it is visible because
nothing stands to its right at that depth.

Once the definition is "one node per level", the two level techniques of
[problem 102](../0102-binary-tree-level-order-traversal/README.md) apply directly:

- **Breadth-first** with the size-snapshot loop: take the last node of each level.
- **Depth-first** carrying the depth, visiting the **right child first**: the first node reached at each new
  depth is the rightmost one. The test `depth == len(result)` recognises "first time at this depth".

The DFS version is a neat reuse of problem 102's second approach: there children were visited left to right to
fill levels in order; here the order of the two recursive calls is swapped and only the first arrival is kept.

## Approaches

### 1. Breadth-first: the last node of each level

**Complexity.** O(n) time, O(w) space.

**Choose it when** asked this question.

<!-- code: bfs_last_of_level -->

### 2. Depth-first, right child first: the first node seen at each depth

**Complexity.** O(n) time, O(h) stack.

**Choose it when** recursion is preferred. Swapping the two calls gives the **left** side view.

<!-- code: dfs_right_first -->

## The general form

See the per-level table in problem 102: *one value per level.*

- 199 Right Side View (last of the level), left side view (first), 513 Find Bottom Left Tree Value (first of the
  last level).
- 515 Find Largest Value in Each Tree Row, 637 Average of Levels.
- 116 / 117 Populating Next Right Pointers: link the nodes of each level instead of reporting one.
- 545 Boundary of Binary Tree, 314 / 987 vertical orders: views from other directions.

## Edge cases

- Empty tree.
- A left subtree deeper than the right one (left nodes become visible).
- A left chain: every node is visible.

## Related problems

- 102 Binary Tree Level Order Traversal, 116 Populating Next Right Pointers in Each Node, 513 Find Bottom Left
  Tree Value, 545 Boundary of Binary Tree.
