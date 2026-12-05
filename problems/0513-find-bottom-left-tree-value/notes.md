## The task

Return the value of the **leftmost node in the last (deepest) row** of a binary tree.

## Background

"Row" means a level: the answer is the first node of the deepest level, in left-to-right order. It is **not**
necessarily reached by always going left (the deepest level may lie entirely in a right subtree), and it need
not be a left child.

**Level order, then pick.** A breadth-first search level by level, remembering the first node of each level,
ends with the first node of the last level.

**A neater BFS: go right to left.** Enqueue the **right child before the left** one. Each level is then
processed from right to left, and levels still come in order, so the **very last node dequeued** is the
leftmost node of the bottom level. No level boundaries need tracking.

**DFS with depth.** A preorder traversal that visits left before right reaches, at every depth, the leftmost
node of that depth **first**. So: carry the depth, and whenever a node is deeper than anything seen so far,
record it (strictly deeper: later nodes at the same depth are further right). This is the same device as
problem 199 (right side view: visit right first, record the first node per depth).

Both are O(n); BFS uses memory proportional to the widest level, DFS to the height.

## Approaches

### 1. Breadth-first search adding the right child first: the last node visited is the answer

**Complexity.** O(n) time, O(w) space for the queue (w = maximum width).

**Choose it when** asked this question.

<!-- code: bfs_right_to_left -->

### 2. Depth-first search, left before right: remember the first node seen at each new maximum depth

**Complexity.** O(n) time, O(h) space.

**Choose it when** the tree is wide and shallow, or to show the "first node per depth" idea.

<!-- code: dfs_first_at_depth -->

## The general form

*One node (or value) per level of a tree:* BFS by levels, or DFS recording the first visit at each depth.

| Problem | Per level |
|---|---|
| 513 Find Bottom Left Tree Value | first node of the last level |
| 199 Binary Tree Right Side View | last node of every level |
| 515 Find Largest Value in Each Tree Row | maximum |
| 637 Average of Levels, 1161 Maximum Level Sum | average / sum |
| 102 / 103 / 107 Level Order Traversals | all nodes |
| 1302 Deepest Leaves Sum | sum of the last level |

## Edge cases

- A single node.
- The deepest level only in the right subtree.
- The leftmost deepest node being a right child.

## Related problems

- 199 Binary Tree Right Side View, 102 Binary Tree Level Order Traversal, 515, 1302 Deepest Leaves Sum.
