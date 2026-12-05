## The task

A binary tree is given by its parent array. Removing a node (and its edges) splits the tree into parts; its *score* is
the product of the part sizes. Count the nodes with the highest score.

## Background

**The parts after removing `v`:** each child's subtree, plus everything outside `v`'s subtree (`n − size[v]` nodes, if
that is not zero). So all we need are subtree sizes.

**Subtree sizes, children first.** Process the nodes in an order where every child comes before its parent (start
from leaves, or reverse a top-down order). Scores can reach about 10¹⁰, so use 64-bit numbers.

## Approaches

### 1. Removing a node splits the tree into its children's subtrees and the rest (n minus its own subtree); compute subtree sizes, multiply the parts, count how often the best score appears

**Complexity.** O(n).

<!-- code: subtree_sizes -->

## The general form

*"Remove a node, look at the pieces": subtree sizes give every piece.*

- 2049 Count Nodes With the Highest Score.
- 834 Sum of Distances in Tree.

## Edge cases

- Two nodes (both score 1).
- The root (no part above it).

## Related problems

- 834.
