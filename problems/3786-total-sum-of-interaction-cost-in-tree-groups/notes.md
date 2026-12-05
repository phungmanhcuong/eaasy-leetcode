## The task

Every node of a tree belongs to a group. For every pair of nodes in the same group, add the number of edges between them. Return the total.

## Background

**Count per edge, not per pair.** An edge lies on the path between two nodes exactly when it separates them. For the edge above node `v`, a group with
`k` members in `v`'s subtree and `t` members overall has `k · (t − k)` pairs split by that edge. Add this over all edges and all groups.

**Subtree counts.** Going from the leaves up, add each child's group counts into its parent's.

## Approaches

### 1. The distance between two nodes is the number of edges on their path; an edge lies on the path of every same-group pair split by it, which is (group members below it) * (group members above it); add that over every edge and every group

**Complexity.** O(n · G) for `G` groups.

<!-- code: count_per_edge -->

## The general form

*Sum of distances over pairs in a tree: count, for each edge, how many pairs it separates.*

- 3786 Total Sum of Interaction Cost in Tree Groups.
- 834 Sum of Distances in Tree.

## Edge cases

- Every node in its own group (0).

## Related problems

- 834.
