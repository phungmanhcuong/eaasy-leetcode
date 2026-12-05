## The task

Remove edges from a weighted tree so that every node has at most `k` edges left. Return the largest possible total weight of the edges left.

## Background

**Two values per node.** For each node's subtree, compute:

- `drop`: the best score if the edge to its parent is removed (the node may keep up to `k` child edges);
- `keep`: the best score if the edge to its parent stays (only `k − 1` child edges).

**Choosing child edges.** By default every child edge is removed (add the child's `drop`). Keeping the edge to child `c` changes the score by
`w + keep(c) − drop(c)`. Sort these gains and take the biggest positive ones, as many as there is room for.

## Approaches

### 1. For each node, compute the best subtree score when its parent edge is kept (room for k - 1 child edges) and when it is dropped (room for k); keeping a child edge gains (weight + child's 'kept' score - child's 'dropped' score); take the biggest positive gains up to the room left

**Complexity.** O(n log n).

<!-- code: best_gains -->

## The general form

*Tree DP with a degree limit: two states per node (parent edge kept or not), choose the best child gains greedily.*

- 3367 Maximize Sum of Weights after Edge Removals.
- 968 Binary Tree Cameras.

## Edge cases

- `k` at least the largest degree (keep every edge).

## Related problems

- 968.
