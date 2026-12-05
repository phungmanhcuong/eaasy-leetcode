## The task

Flip nodes between red and blue; flipping node `u` costs the size of its subtree. Make the red nodes form one connected piece (or have none). Return the
least total cost.

## Background

**Choose the final red set.** The red nodes at the end form a connected set `S` (or none). A node must be flipped if its colour differs from what `S`
says, so the cost is fixed once `S` is chosen.

**Start from "all blue".** Turning every red node blue costs the sum of their subtree sizes. Keeping a set `S` red changes that cost: each red node in
`S` no longer needs a flip (−size), each blue node in `S` now needs one (+size). So we want the connected set with the smallest total change (or the
empty set, change 0).

**Best connected set.** For each node `v`, the best set with `v` at its top is `v`'s own change plus every child's best part that is negative (only
take parts that help). The answer is "all blue" plus the smallest of these, or plus 0.

## Approaches

### 1. Turning every red node blue costs the sum of their subtree sizes; keeping a connected set S red changes that by +size for each blue node in S and -size for each red node in S; find the connected set with the smallest change using the classic tree DP (a node plus every child part that helps)

**Complexity.** O(n).

<!-- code: best_connected_set -->

## The general form

*Best connected subtree with node weights: a node plus each child's best part when it is positive (or negative, when minimising).*

- 4108 Minimum Cost to Make Red Nodes Connected.
- 2378 Choose Edges to Maximize Score in a Tree.

## Edge cases

- No red nodes (0).
- One node.

## Related problems

- 124.
