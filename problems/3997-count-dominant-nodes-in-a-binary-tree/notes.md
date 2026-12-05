## The task

A node is *dominant* if its value equals the largest value in its subtree. Count the dominant nodes of a complete binary tree.

## Background

**Children first.** A subtree's largest value is the larger of the node's value and its children's largest values. Compute it bottom-up and count the
nodes whose own value is at least everything below them. The tree is complete, so its depth is only about log₂ n and plain recursion is safe.

## Approaches

### 1. Compute each subtree's largest value from its children's; a node counts when its own value is that largest value

**Complexity.** O(n).

<!-- code: subtree_max -->

## The general form

*Properties of every subtree: one post-order pass returning a summary (here the maximum).*

- 3997 Count Dominant Nodes in a Binary Tree.
- 1448 Count Good Nodes in Binary Tree.

## Edge cases

- Equal values (a node equal to the maximum counts).
- Leaves (always dominant).

## Related problems

- 1448.
