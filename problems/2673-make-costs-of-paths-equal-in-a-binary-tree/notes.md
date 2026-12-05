## The task

A perfect binary tree has nodes numbered 1 to `n` (node `i` has children `2i` and `2i + 1`), each with a cost. You may
increase costs. Make every root-to-leaf path cost the same, using the smallest total increase.

## Background

**Fix it from the bottom up.** Two sibling subtrees must end up with equal path costs below their parent. The cheapest fix
is to raise the cheaper side to match the dearer side; raising anything higher up would affect both sides equally and
not help. Then the parent passes its own cost plus the larger child cost upwards.

## Approaches

### 1. Work from the bottom of the tree up: the two children's path costs must match, so raise the cheaper one to the dearer one; then pass the larger cost up to the parent

**Complexity.** O(n).

<!-- code: balance_children -->

## The general form

*Make all root-to-leaf paths equal: balance siblings from the bottom up.*

- 2673 Make Costs of Paths Equal in a Binary Tree.
- 979 Distribute Coins in Binary Tree.

## Edge cases

- One node (0).

## Related problems

- 979.
