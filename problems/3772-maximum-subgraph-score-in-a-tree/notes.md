## The task

Each node of a tree is good or bad. A connected group of nodes scores (good nodes) − (bad nodes). For every node, return the best score of a connected
group that contains it.

## Background

**Score each node** +1 if good and −1 if bad.

**Two passes (rerooting).**

1. Downwards: the best group containing `v` inside its own subtree is `v`'s score plus every child's best group, but only children that add something
   positive.
2. Upwards: for a child `v` of `p`, the best group around `p` without `v`'s part is `best[p] − max(0, down[v])`. If that is positive, `v` adds it.

## Approaches

### 1. Score a node +1 if good and -1 if bad; first compute, for each node, the best connected part going down into its subtree (add children only when they help); then a second pass adds the best part coming from the parent's side, so every node gets its best part containing it

**Complexity.** O(n).

<!-- code: down_then_up -->

## The general form

*"Best answer for every node as a root": a downward DP, then a second pass that brings in the parent's side (rerooting).*

- 3772 Maximum Subgraph Score in a Tree.
- 834 Sum of Distances in Tree.

## Edge cases

- Every node bad (each answer is −1).

## Related problems

- 834.
