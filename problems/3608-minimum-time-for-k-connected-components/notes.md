## The task

Each edge has a time. At time `t`, every edge with time `≤ t` is removed. Return the smallest `t` at which the graph has at least `k` connected
groups.

## Background

**Think backwards.** After time `t`, only edges with time `> t` remain. Add edges from the latest time downwards with union-find and watch the number
of groups.

**The first edge that would go too far.** If adding the next edge (one that joins two groups) would leave fewer than `k` groups, that edge has to be
removed, so `t` must be at least its time. Its time is enough: every edge kept is later, and those leave at least `k` groups.

## Approaches

### 1. Removing every edge with time <= t keeps only the later edges; add edges from the latest time down with union-find, and the first edge that would drop the group count below k gives the answer (its time)

**Complexity.** O(E log E).

<!-- code: add_late_edges_first -->

## The general form

*Deleting edges over time is hard; adding them in reverse with union-find is easy.*

- 3608 Minimum Time for K Connected Components.
- 1579 Remove Max Number of Edges to Keep Graph Fully Traversable.

## Edge cases

- Already at least `k` groups with all edges (0).

## Related problems

- 1579.
