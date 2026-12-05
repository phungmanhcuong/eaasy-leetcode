## The task

Add weighted edges (weight 0 or 1) one at a time. Skip an edge if adding it would create a cycle whose weights add up to an odd number. Return how many
edges are added.

## Background

**Labels instead of cycles.** Every cycle has an even weight exactly when each node can get a label 0 or 1 such that every edge's weight equals the XOR
of its two ends' labels. (Going around a cycle, the XORs cancel out, so its weight is even.)

**Union-find with labels.** Store, for each node, its label relative to its group's root. A new edge inside one group is fine only if
`label(u) ^ label(v) = w`. An edge between two groups is always fine: flip one group's labels if needed and merge.

## Approaches

### 1. Every cycle is even exactly when each node can get a label 0 or 1 so that an edge's weight equals the XOR of its ends' labels; union-find that stores each node's label relative to its root accepts an edge when it agrees with those labels (or joins two groups)

**Complexity.** O(m · α(n)).

<!-- code: parity_union_find -->

## The general form

*Constraints of the form "x XOR y = w" added online: union-find that also stores each node's XOR to its root.*

- 3887 Incremental Even-Weighted Cycle Queries.
- 785 Is Graph Bipartite?

## Edge cases

- An edge inside a group that disagrees (skipped; it never joins anything).

## Related problems

- 785, 990.
