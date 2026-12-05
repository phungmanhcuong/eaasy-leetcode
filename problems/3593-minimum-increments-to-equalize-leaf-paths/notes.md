## The task

A tree is rooted at node 0, and each node has a cost. A root-to-leaf path's score is the sum of its costs. You may raise the costs of some nodes
(by any amount). Make every root-to-leaf path have the same score, while changing as few nodes as possible.

## Background

**The target is the heaviest path.** Costs only go up, so every path must reach the heaviest one.

**Fix it from the bottom.** At a node, look at its children's heaviest paths down. Every child whose heaviest path is lighter than the best child's
must be raised. Raising that child once (by the difference) lifts every path through it, so one change per such child is enough. Inside each child's
subtree, the same rule has already made all its paths equal.

## Approaches

### 1. Work from the leaves up: each node's heaviest path down is its cost plus its heaviest child path; at each node, every child whose heaviest path is lighter than the heaviest child's must be raised once (raising the child itself is enough)

**Complexity.** O(n).

<!-- code: raise_lighter_children -->

## The general form

*Make all root-to-leaf sums equal with few changes: work bottom-up and fix each child that falls short, at the child itself.*

- 3593 Minimum Increments to Equalize Leaf Paths.
- 2673 Make Costs of Paths Equal in a Binary Tree.

## Edge cases

- A single path (0).

## Related problems

- 2673.
