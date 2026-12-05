## The task

Nodes have scores. Find a path of exactly 4 different nodes (connected by edges in order) with the highest total score,
or return −1.

## Background

**Fix the middle edge.** A path `a – b – c – d` has a middle edge `b – c`. For each edge, pick the best neighbour `a` of
`b` and the best neighbour `d` of `c`, as long as all four nodes are different.

**Only the top 3 neighbours matter.** The best neighbour of `b` might be `c` or might be the chosen `d`. Those are at most
two nodes to avoid, so one of `b`'s three best neighbours always works if any does. Keeping only 3 neighbours per node
makes each edge cost O(9).

## Approaches

### 1. A 4-node path a-b-c-d has a middle edge b-c; for every edge, try the best few neighbours of b as a and of c as d (keeping only each node's 3 best neighbours is enough to avoid clashes)

**Complexity.** O(E log E) roughly.

<!-- code: middle_edge -->

## The general form

*Short paths of fixed length: fix the middle, and keep only a few best candidates per node.*

- 2242 Maximum Score of a Node Sequence.
- 1761 Minimum Degree of a Connected Trio in a Graph.

## Edge cases

- No path of 4 nodes (−1).
- The best neighbour is the other middle node.

## Related problems

- 1761.
