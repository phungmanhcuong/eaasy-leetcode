## The task

A tree has edge weights from 1 to 26. For each query `(a, b)`, return the fewest edge changes that make every edge on the
path from `a` to `b` the same weight. Queries are independent.

## Background

**Per path: keep the most common weight.** The answer is the path length minus the count of its most common weight. So we need
the count of each weight on the path.

**Counts from the root.** Root the tree at 0. For each node, count the edges of each weight on its path from the root. The path
`a – b` goes up to their lowest common ancestor (LCA) and down again, so its counts are

```text
cnt[a][w] + cnt[b][w] - 2 * cnt[lca][w]
```

**Finding the LCA fast.** *Binary lifting*: store each node's 1st, 2nd, 4th, 8th… ancestor. Lift the deeper node to the same
depth, then lift both together while their ancestors differ.

## Approaches

### 1. Root the tree; for each node count, per weight 1..26, the edges with that weight on its path from the root; a query path's counts are cnt[u] + cnt[v] - 2 cnt[lca]; keep the most common weight and change the rest

**Complexity.** O((n + q) · (26 + log n)).

<!-- code: lca_counts -->

## The general form

*Many path questions in a tree: counts from the root plus the LCA.*

- 2846 Minimum Edge Weight Equilibrium Queries in a Tree.
- 1483 Kth Ancestor of a Tree Node.

## Edge cases

- `a = b` (0 changes).

## Related problems

- 1483.
