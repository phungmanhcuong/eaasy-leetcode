## The task

Same weights as [problem 3558](../3558-number-of-ways-to-assign-edge-weights-i/README.md) (each edge 1 or 2), but each query names two nodes. Count
the choices on the path between them that make the total odd.

## Background

**Only the path length matters.** As in 3558, half of the `2^L` choices for a path of `L` edges give an odd total: `2^(L − 1)`. A path of 0 edges
has total 0, which is even, so the answer is 0.

**Path length.** `L = depth(a) + depth(b) − 2 · depth(lca(a, b))`, with the lowest common ancestor from binary lifting.

## Approaches

### 1. For each query, find the number of edges L between the two nodes with the lowest common ancestor; half of the 2^L weight choices give an odd total, so the answer is 2^(L - 1), or 0 when the nodes are the same

**Complexity.** O((n + q) log n).

<!-- code: path_length_by_lca -->

## The general form

*Questions about a tree path: get its length from depths and the lowest common ancestor.*

- 3559 Number of Ways to Assign Edge Weights II.
- 3558 Number of Ways to Assign Edge Weights I.

## Edge cases

- The same node twice (0).

## Related problems

- 3558.
