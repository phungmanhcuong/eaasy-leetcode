## The task

Some nodes of a tree hold a coin. From your current node you can collect every coin within distance 2, or move to a
neighbour. Start anywhere, collect every coin, and return to the start. Return the fewest edge moves.

## Background

**Throw away useless branches.** A leaf with no coin never needs a visit; remove it, and keep removing new coinless leaves.

**Coins can be collected from 2 steps away.** After that, every leaf holds a coin, and its coin (and its neighbour's) can be
collected from 2 steps further in. So remove two more layers of leaves.

**What is left must be walked.** Every remaining edge is crossed once going out and once coming back: twice the number of
remaining edges (0 if at most one node is left).

## Approaches

### 1. First cut away every leaf branch that has no coin (it never needs a visit); then cut two more layers of leaves, since coins within distance 2 can be collected from further in; every remaining edge is walked twice

**Complexity.** O(n).

<!-- code: trim_leaves -->

## The general form

*Tree tours: peel off leaves that do not matter, then each remaining edge costs two crossings.*

- 2603 Collect Coins in a Tree.
- 1443 Minimum Time to Collect All Apples in a Tree.

## Edge cases

- No coins (0).
- All coins close together (0).

## Related problems

- 1443.
