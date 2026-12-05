## The task

For each query, imagine removing the subtree of the node with that value (the queries are independent). Return the
tree's height (edges on the longest root-to-leaf path) after each removal.

## Background

**The longest path through a node** is `depth(v) + height(v)`: down from the root to `v`, then down to `v`'s deepest leaf.

**What removing `v` leaves.** Every root-to-leaf path goes through exactly one node at `v`'s depth (if it is that long).
Removing `v`'s subtree kills the paths through `v` and keeps the others. So the new height is the best
`depth + height` among the **other** nodes at `v`'s depth. If `v` is alone at its depth, the new height is `depth(v) − 1`
(its parent's level).

**Top two per depth.** Keep the best and second-best `depth + height` for each depth. If `v` holds the best, use the second;
otherwise use the best. Each query is then O(1).

## Approaches

### 1. For each node, depth + height is the longest root path through it; the tree's height without v's subtree is the best such value among the other nodes at v's depth (or depth(v) - 1 if none); keep the top two per depth

**Complexity.** O(n + q).

<!-- code: top_two_per_depth -->

## The general form

*"Best answer without item x" for many x: keep the top two, and use the second when x is the first.*

- 2458 Height of Binary Tree After Subtree Removal Queries.
- 238 Product of Array Except Self.

## Edge cases

- A node alone at its depth.
- Two nodes tied for the best path at a depth.

## Related problems

- 238.
