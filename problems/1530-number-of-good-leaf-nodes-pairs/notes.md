## The task

Count the pairs of **leaves** whose shortest path in the tree has length at most `distance`.

## Background

**Every leaf-to-leaf path turns at one node**: the lowest node that has one leaf on its left side and the
other on its right side. So count each pair at that turning node.

**Each subtree reports its leaves by depth.** For every node, keep a small list: how many leaves are 0, 1,
2, … steps below it (only up to `distance`; deeper leaves can never be part of a short enough pair).

**At a node:** a leaf `a` steps below the left child and a leaf `b` steps below the right child are
`a + 1 + b + 1` apart. Count all such combinations with `a + b + 2 ≤ distance`. Then pass the merged list up,
shifted by one step.

`distance ≤ 10`, so each node costs at most about 100 steps.

**Related:** 543 (diameter), 863 (nodes at distance k), 2385.

## Approaches

### 1. Each subtree reports how many leaves it has at each distance (up to the limit); at a node, pair left leaves with right leaves whose distances add up to at most the limit

**Complexity.** O(n · distance²) time.

<!-- code: leaf_distance_counts -->

## The general form

*Pairs of nodes in a tree: count each pair at the node where its path turns, using summaries from the two
sides.*

- 1530 Number of Good Leaf Nodes Pairs.
- 543 Diameter of Binary Tree.
- 2246 Longest Path With Different Adjacent Characters.

## Edge cases

- A single node (0).
- A large limit (every pair of leaves).

## Related problems

- 543, 2246.
