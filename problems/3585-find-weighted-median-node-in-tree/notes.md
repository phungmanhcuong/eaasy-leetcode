## The task

In a weighted tree, each query names nodes `u` and `v`. Walking from `u` to `v`, return the first node where the distance walked is at least half of
the whole path's weight.

## Background

**Split the path at the lowest common ancestor `c`.** The walk goes up from `u` to `c`, then down to `v`. Root distances give every length.

- If the part from `u` up to `c` already reaches half, the answer is on that part: climb from `u` with binary lifting while the distance walked is
  still short of half; the answer is one step above where the climbing stops.
- Otherwise the answer is on the part from `c` down to `v`. The condition "walked at least half" holds for every node from the answer down to `v`.
  Climb from `v` while the next node up still meets it; where the climbing stops is the answer.

## Approaches

### 1. With binary lifting, find the path's lowest common ancestor and its total weight D; walking from u, the median is the first node where the distance covered reaches half of D; if that happens before the common ancestor, climb from u, otherwise climb from v while the condition still holds

**Complexity.** O((n + q) log n).

<!-- code: lift_to_half -->

## The general form

*"First node on a tree path where a running total passes a value": split at the lowest common ancestor and binary-search each half with lifting.*

- 3585 Find Weighted Median Node in Tree.
- 1483 Kth Ancestor of a Tree Node.

## Edge cases

- `u = v` (the node itself).

## Related problems

- 3553, 1483.
