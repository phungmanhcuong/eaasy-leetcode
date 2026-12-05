## The task

A *star* is a centre node plus some of its neighbours. Its sum is the total of their values. Return the largest star sum
using at most `k` neighbours.

## Background

**For each centre, pick the best neighbours.** Only neighbours with a positive value help, and among those, the biggest. So
add the centre's value and its top `k` positive neighbour values. The centre itself must always be included.

## Approaches

### 1. A star is a centre plus up to k of its neighbours; for each centre, add its value and its k biggest positive neighbour values; take the best centre

**Complexity.** O(n + E log E).

<!-- code: best_neighbours -->

## The general form

*Best "node plus some neighbours": per node, take the top k useful neighbours.*

- 2497 Maximum Star Sum of a Graph.
- 2242 Maximum Score of a Node Sequence.

## Edge cases

- All neighbours negative (the centre alone).
- `k = 0`.

## Related problems

- 2242.
