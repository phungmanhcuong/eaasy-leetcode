## The task

Every node that has children wipes the scores of one child's whole subtree: it may (op 0) or must (op 1) do so. Return the largest possible total score.

## Background

**The order does not matter.** Wiping sets scores to 0, and wiping something twice changes nothing. So each node simply picks which child subtree to
wipe (if any), and a node's score counts if no node above it wiped its branch.

**Bottom-up DP.** `best[v]` is the best total inside `v`'s subtree. It is `score[v]` plus the children's `best`, minus the child we wipe. Wipe the child
with the smallest `best`: always for op 1, and for op 0 only if that value is negative.

The parent labels are not in order, so visit nodes in reverse BFS order (children before parents).

## Approaches

### 1. The order of the operations does not matter, so each node just picks which child subtree to wipe; best[v] = score[v] + the children's best values, minus the smallest of them if that helps (op 0) or always (op 1)

**Complexity.** O(n).

<!-- code: cut_the_worst_child -->

## The general form

*Each node removes one child's subtree: tree DP that drops the worst child.*

- 4112 Maximize Score After Zeroing Subtrees.
- 2925 Maximum Score After Applying Operations on a Tree.

## Edge cases

- One node (no operation: its own score).
- op 1 with only good children (it still has to wipe one).

## Related problems

- 2925.
