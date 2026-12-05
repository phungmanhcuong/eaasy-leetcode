## The task

A tree has a value on each node. Delete some edges so that every remaining piece has the same total value. Return the most
edges you can delete.

## Background

**Fix the number of pieces `k`.** Every piece must have value `total / k`, so `k` must divide the total. More pieces means
more deleted edges, so try `k` from `n` downwards and stop at the first that works.

**Checking one `k`: greedy from the leaves.** Walk from the leaves upwards, adding each node's leftover value to its
parent. When a subtree's leftover reaches exactly the target, cut it off (its leftover becomes 0). If it ever goes over,
this `k` fails. Values are positive, so cutting as soon as you can is always right.

The total is at most 10⁶, which has few divisors, so few values of `k` get a full check.

## Approaches

### 1. All parts must have value total / k; try k from n down; walk the tree from the leaves up, cutting off a subtree as soon as its sum reaches the target (and failing if it goes over); the first k that works gives k - 1 deleted edges

**Complexity.** O(n · number of divisors of the total).

<!-- code: try_part_counts -->

## The general form

*Split a tree into equal parts: try each part count, cut greedily from the leaves.*

- 2440 Create Components With Same Value.
- 2049 Count Nodes With the Highest Score.

## Edge cases

- One node (0).
- All values equal (every edge can go).

## Related problems

- 2049.
