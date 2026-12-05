## The task

The root is at level 1. Return the **smallest level** whose node values have the **maximum sum**.

## Background

**Level-order traversal with a per-level aggregate.** Process the queue one level at a time (take a
snapshot of its size, or build the next level as a new list); add up the level; compare with the best.

**Details.**

- Initialise the best sum with −∞, not 0: all values may be negative.
- Use a strict comparison so that a later level with an equal sum does not replace an earlier one.

**DFS alternative.** Pass the depth down and accumulate `sums[depth]`; then take the first maximum. Same
O(n).

**The level-by-level skeleton** solves 102 (list the levels), 637 (averages), 515 (largest value per row),
199 (right side view), 103 (zigzag), 1302 (deepest leaves sum), 2583 (k-th largest level sum).

## Approaches

### 1. BFS level by level, summing each level and keeping the first level with the largest sum

**Complexity.** O(n) time, O(width) space.

<!-- code: bfs_level_sums -->

## The general form

*One value per level of a tree: BFS in rounds.*

- 1161 Maximum Level Sum of a Binary Tree.
- 102 Binary Tree Level Order Traversal, 637 Average of Levels.
- 515 Find Largest Value in Each Tree Row.
- 1302 Deepest Leaves Sum, 2583 Kth Largest Sum in a Binary Tree.

## Edge cases

- A single node (level 1).
- All sums negative.
- Equal sums on several levels (the smallest level).

## Related problems

- 102, 637, 515, 1302.
