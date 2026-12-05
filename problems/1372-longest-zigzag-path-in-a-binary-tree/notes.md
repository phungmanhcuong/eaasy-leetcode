## The task

A *zigzag path* goes down the tree changing direction at every step: left, right, left, … (or right, left,
…). Its length is the number of edges. Return the longest zigzag path anywhere in the tree.

## Background

**Carry two facts down the tree:** how long the zigzag ending at the current node is, and which way the last
step went.

- Stepping in the **opposite** direction continues the zigzag: length + 1.
- Stepping in the **same** direction breaks it; a new zigzag starts with this one edge: length 1.

The answer is the largest length seen at any node. The root starts with length 0. (For the root's first
step, either direction gives length 1, which the rule above produces.)

**Related "pass state down a tree" problems:** 1026, 1448, 124.

## Approaches

### 1. Walk down carrying the zigzag length so far and the direction just taken; going the other way extends it, the same way restarts at 1

**Complexity.** O(n) time, O(height) space.

<!-- code: carry_direction -->

## The general form

*Longest path with a pattern in a tree: carry the path's state downward.*

- 1372 Longest ZigZag Path in a Binary Tree.
- 1026 Maximum Difference Between Node and Ancestor.
- 687 Longest Univalue Path.

## Edge cases

- A single node (0).
- A straight chain (1).
- The longest zigzag starting in the middle of the tree.

## Related problems

- 1026, 687.
