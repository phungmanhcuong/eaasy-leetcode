## The task

Remove some edges of a tree so that every remaining piece has a value sum divisible by `k`. The total of all values is
divisible by `k`. Return the most pieces you can get.

## Background

**Cut from the bottom up.** Work out each subtree's sum, starting at the leaves. If a subtree's sum is divisible by `k`, cut
the edge above it: it becomes its own piece, and the part above still has a sum divisible by `k` once it is complete.
Cutting as soon as possible never hurts, so this greedy gives the most pieces.

## Approaches

### 1. Add up each subtree's values from the leaves up; whenever a subtree's sum is divisible by k, cut it off as its own piece (count it) and pass 0 up instead

**Complexity.** O(n).

<!-- code: subtree_sums -->

## The general form

*Cut a tree into pieces with a sum rule: subtree sums from the leaves up, cut as soon as a subtree qualifies.*

- 2872 Maximum Number of K-Divisible Components.
- 2440 Create Components With Same Value.

## Edge cases

- One node.

## Related problems

- 2440.
