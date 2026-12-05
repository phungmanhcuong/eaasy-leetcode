## The task

Return a list with the largest value of each row (level) of a binary tree, from the root's level downwards.

## Background

A **per-level aggregate**: the template of problem 102 (level order traversal) with "maximum" as the operation.

**BFS by levels.** Process the queue in batches: the number of nodes in the queue at the start of a round is
exactly the size of the current level. Take the maximum over the batch while enqueuing the children, which form
the next level.

**DFS with a depth parameter.** Any traversal can compute per-level results if each node knows its depth: keep a
list indexed by depth. When a depth is reached for the first time (`depth == len(result)`), append the node's
value; otherwise update the stored maximum. The order of visiting does not matter for a maximum, so preorder is
as good as any.

**Initial value.** Node values can be the smallest 32-bit integer, so the running maximum of a level must start
from a value of the level (or from the smallest possible integer), never from 0.

The two forms trade memory: BFS holds one level (up to n/2 nodes on a full tree), DFS holds one root-to-leaf
path.

## Approaches

### 1. Breadth-first search level by level, taking the maximum of each level

**Complexity.** O(n) time, O(w) space for the widest level.

**Choose it when** asked this question.

<!-- code: bfs_levels -->

### 2. Depth-first search that updates the maximum stored for the node's depth

**Complexity.** O(n) time, O(h) space besides the output.

**Choose it when** recursion is preferred or the tree is very wide.

<!-- code: dfs_with_depth -->

## The general form

See the per-level table in [problem 513](../0513-find-bottom-left-tree-value/README.md). The level-order
skeleton with different aggregates: maximum (515), average (637), sum (1161, 1302), rightmost (199), leftmost
of the last level (513), zig-zag lists (103), next pointers (116).

## Edge cases

- The empty tree.
- Negative values and the smallest integer.
- Levels with a single node.

## Related problems

- 102 Binary Tree Level Order Traversal, 637 Average of Levels in Binary Tree, 199, 1161 Maximum Level Sum of a
  Binary Tree.
