## The task

A complete binary tree has nodes numbered like a heap: node `v` has children `2v` and `2v + 1`. Each query adds an edge
between two nodes; return the length of the cycle it creates (the queries do not affect each other).

## Background

**The cycle is the path between the two nodes plus the new edge.** The path goes up to their lowest common ancestor.

**Walking up is easy here:** the parent of `v` is `v / 2`. The bigger number is never higher in the tree than the smaller,
so always move the bigger one up until they meet, counting the steps.

## Approaches

### 1. In this tree the parent of v is v / 2; walk the larger of the two nodes up until they meet, counting the steps; the cycle adds the new edge, so its length is steps + 1

**Complexity.** O(log n) per query.

<!-- code: climb_to_common -->

## The general form

*Heap-numbered trees: the parent is `v / 2`; climb the bigger node to find the common ancestor.*

- 2509 Cycle Length Queries in a Tree.
- 236 Lowest Common Ancestor of a Binary Tree.

## Edge cases

- One node is an ancestor of the other.

## Related problems

- 236.
