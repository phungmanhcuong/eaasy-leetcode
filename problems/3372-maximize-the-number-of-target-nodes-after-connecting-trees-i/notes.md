## The task

You may add one edge between a node of tree 1 and a node of tree 2. For each node `i` of tree 1 (separately), return the most nodes that can be
within distance `k` of `i` after adding that edge.

## Background

**The two trees add up.** Nodes of tree 1 within `k` of `i` are not affected by the new edge. For tree 2, the edge itself takes 1 step, so we
want the tree-2 node with the most nodes within `k − 1`, and connect `i` to it. That best value is the same for every `i`.

**Small trees.** With at most 1000 nodes each, a BFS from every node (stopping at the distance limit) is fast enough.

## Approaches

### 1. Count, for each node of tree 1, the nodes within distance k; the new edge costs 1, so from tree 2 the best is the node with the most neighbours within distance k - 1; BFS from every node (the trees are small)

**Complexity.** O(n² + m²).

<!-- code: count_within -->

## The general form

*Join two graphs with one edge: each side's contribution can be optimised on its own.*

- 3372 Maximize the Number of Target Nodes After Connecting Trees I.
- 3373 Maximize the Number of Target Nodes After Connecting Trees II.

## Edge cases

- `k = 0` (tree 2 adds nothing).

## Related problems

- 3373.
