## The task

A tree is *Even-Odd* if, counting levels from 0 at the root:

- on every **even** level, all values are **odd** and strictly increase from left to right;
- on every **odd** level, all values are **even** and strictly decrease from left to right.

Is the tree Even-Odd?

## Background

**Visit the tree level by level** (breadth-first search). Within a level, compare each value with the one to
its left and check its parity (odd or even).

## Approaches

### 1. Walk the tree level by level; on even levels values must be odd and strictly increasing, on odd levels even and strictly decreasing

**Complexity.** O(n) time, O(width of the tree) space.

<!-- code: bfs_levels -->

## The general form

*Rules about each level of a tree: breadth-first search, one level at a time.*

- 1609 Even Odd Tree.
- 102 Binary Tree Level Order Traversal.
- 515 Find Largest Value in Each Tree Row.

## Edge cases

- A single node (must be odd).
- Equal neighbours on a level (not strictly ordered).

## Related problems

- 102, 515.
