## The task

Return the average value of the nodes on each level of a binary tree, from the root's level downwards.

## Background

The level-order skeleton of problem 102 with **average** as the per-level aggregate (problem 515 used the
maximum).

**BFS by levels.** The queue's size at the start of a round is the number of nodes on that level: sum exactly
that many values, divide, and continue with the children.

**DFS with depth.** Collect a **sum and a count per depth** in two lists indexed by depth; the averages are
computed at the end. An average cannot be updated from "the previous average" without the count, so both
quantities are kept.

**Overflow.** Node values go up to 2³¹ − 1 and a level can hold thousands of them: the level's sum does not fit
in 32 bits. Accumulate in a `long` (or a `double`); dividing each value before adding would lose precision.

**Division.** Convert before dividing: `(double) sum / size`. Integer division would truncate (`29 / 2 = 14`).

## Approaches

### 1. Breadth-first search; average each level

**Complexity.** O(n) time, O(w) space for the widest level.

**Choose it when** asked this question.

<!-- code: bfs_levels -->

### 2. Depth-first search collecting a sum and a count per depth

**Complexity.** O(n) time, O(h) space besides the per-level lists.

**Choose it when** recursion is preferred.

<!-- code: dfs_sum_and_count -->

## The general form

See the per-level table in [problem 513](../0513-find-bottom-left-tree-value/README.md): maximum (515), average
(637), sum (1161), rightmost (199), all nodes (102).

## Edge cases

- A single node.
- Sums that overflow 32 bits.
- Negative values; levels whose values cancel.
- Averages that are not integers.

## Related problems

- 102 Binary Tree Level Order Traversal, 515 Find Largest Value in Each Tree Row, 1161, 199.
