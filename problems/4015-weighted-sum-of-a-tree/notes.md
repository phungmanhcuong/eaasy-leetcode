## The task

The root has depth 1 and the tree's height is its largest depth. A node at depth `d` weighs `nums[i] · (height − d + 1)`. Return the sum of all weights.

## Background

**Depths first.** A BFS from the root gives every depth (a parent can have a larger label than its child, so label order does not work). The height is
the largest depth. Then add up the weights.

## Approaches

### 1. Find every node's depth with a BFS from the root, take the height as the largest depth, then add nums[i] * (height - depth + 1)

**Complexity.** O(n).

<!-- code: depth_then_sum -->

## The general form

*Weights that depend on depth and height: one BFS for depths, then one pass.*

- 4015 Weighted Sum of a Tree.
- 1302 Deepest Leaves Sum.

## Edge cases

- One node (its value).

## Related problems

- 1302.
