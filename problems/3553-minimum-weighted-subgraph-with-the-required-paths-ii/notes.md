## The task

In a weighted tree, each query names three nodes. Return the smallest total edge weight of a connected part of the tree that contains all three.

## Background

**Half the pair distances.** The smallest part joining three nodes is the union of their paths. Adding the three pairwise path lengths counts each of
its edges exactly twice, so the answer is half that sum.

**Pair distances.** `dist(a, b) = rootDist(a) + rootDist(b) − 2 · rootDist(lca(a, b))`. Binary lifting finds the lowest common ancestor in
O(log n).

## Approaches

### 1. The smallest subtree joining three nodes weighs half the sum of their three pairwise distances; distances come from root distances and the lowest common ancestor (binary lifting)

**Complexity.** O((n + q) log n).

<!-- code: half_of_pair_distances -->

## The general form

*Distances in a tree: root distances plus the lowest common ancestor. Joining three nodes: half the sum of the pair distances.*

- 3553 Minimum Weighted Subgraph With the Required Paths II.
- 2846 Minimum Edge Weight Equilibrium Queries in a Tree.

## Edge cases

- Two of the three nodes are the same.

## Related problems

- 2846.
