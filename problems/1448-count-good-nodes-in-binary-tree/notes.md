## The task

A node is *good* if no node on the path from the root down to it has a bigger value. Count the good nodes.

## Background

**Carry the largest value seen on the way down.** Each node receives the maximum of the path above it. If
its own value is at least that maximum, it is good. Then it passes `max(path max, own value)` to its
children.

**Related "pass state down a tree" problems:** 1026, 1372, 112.

## Approaches

### 1. Walk down the tree carrying the largest value on the path so far; a node is good if it is at least that value

**Complexity.** O(n) time, O(height) space.

<!-- code: carry_max -->

## The general form

*Conditions about the path from the root: carry a summary of the path down the tree.*

- 1448 Count Good Nodes in Binary Tree.
- 1026 Maximum Difference Between Node and Ancestor.
- 112 Path Sum.

## Edge cases

- A single node (1).
- Equal values (they count as good).
- Negative values.

## Related problems

- 1026, 112.
