## The task

Bob guesses some `[parent, child]` pairs for an unknown root of a tree. Count the nodes that, as the root, make at least `k`
of the guesses correct.

## Background

**Count once, then shift the root.** With node 0 as the root, count the correct guesses directly.

**Moving the root to a neighbour changes one edge only.** If the root moves from `p` to its child `c`, every edge keeps its
direction except `p – c`: the guess `(p, c)` stops being correct and `(c, p)` becomes correct. So each child's count comes
from its parent's in O(1). This is the *rerooting* technique.

## Approaches

### 1. Count the correct guesses with node 0 as the root; moving the root across an edge p-c only changes that edge's direction: lose 1 if (p, c) was guessed, gain 1 if (c, p) was; spread the counts with one more walk

**Complexity.** O(n + g).

<!-- code: reroot_count -->

## The general form

See [problem 834](../0834-sum-of-distances-in-tree/README.md): answers for every root: compute one, then move the root
edge by edge.

- 2581 Count Number of Possible Root Nodes.
- 834 Sum of Distances in Tree.

## Edge cases

- `k = 0` (every node).

## Related problems

- 834.
