## The task

A tree has directed edges. For every node `i`, return the fewest edges to reverse so that every node can be reached from `i`.

## Background

**For one root it is easy.** Walk out from the root. Every edge that points towards the root must be reversed. Count them.

**Moving the root by one edge changes only that edge.** Say the root moves from `p` to its neighbour `v`. All other edges keep
their meaning. The edge between `p` and `v`:

- if it pointed `p → v`, it was fine before, but now it points towards the new root: +1;
- if it pointed `v → p`, it needed a reversal before, but now it is fine: −1.

So compute the answer for node 0 with one walk, then spread it to all nodes with a second walk. This is called *rerooting*.

## Approaches

### 1. Count the reversals needed from node 0 with one walk; moving the root across an edge changes the count by exactly 1 (+1 if the edge pointed away from the old root, -1 if towards it), so a second walk gives every answer

**Complexity.** O(n).

<!-- code: reroot -->

## The general form

*"An answer for every possible root": solve for one root, then work out how the answer changes when the root moves one
edge.*

- 2858 Minimum Edge Reversals So Every Node Is Reachable.
- 834 Sum of Distances in Tree.

## Edge cases

- Two nodes.

## Related problems

- 834.
