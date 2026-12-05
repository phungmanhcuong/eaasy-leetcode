## The task

Put the nodes of a DAG in an order where every edge goes forward (a topological order). The node at position `p` (from 1) earns `score · p`. Return
the most profit.

## Background

**Few nodes.** There are at most 22, so a DP over sets of nodes works.

**State: which nodes are already placed.** If the set is `mask`, the next node gets position `|mask| + 1`, and it may only be placed if all its
parents are in `mask`. `best[mask]` is the most profit for placing exactly those nodes first.

## Approaches

### 1. best[mask] = most profit when the nodes in mask take the first places; the next node must have all its parents in mask and gets position popcount(mask) + 1

**Complexity.** O(2ⁿ · n).

<!-- code: order_by_mask -->

## The general form

*Best order of a few items under "before" rules: bitmask DP over the placed set.*

- 3530 Maximum Profit from Valid Topological Order in DAG.
- 1494 Parallel Courses II.

## Edge cases

- No edges (sort by score).

## Related problems

- 1494.
