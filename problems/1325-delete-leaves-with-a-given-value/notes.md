## The task

Delete every **leaf** whose value equals `target`. If deleting leaves turns their parent into a leaf with the
target value, delete it too, and so on.

## Background

**Children before the parent (post-order).** Clean both subtrees first. Only then can you tell whether the
current node has become a leaf. If it is a leaf and has the target value, return `null`, which removes it
from its parent.

The repeated deletions ("and so on") happen automatically, because each parent is checked after its
children are cleaned.

**Returning the new subtree from each call** is the usual way to delete parts of a tree: 814 (prune subtrees
without a 1), 1080, 1110, 669.

## Approaches

### 1. Clean the children first; then a node that is now a leaf with the target value is removed by returning null

**Complexity.** O(n) time, O(h) space.

<!-- code: post_order_prune -->

## The general form

See [problem 1080](../1080-insufficient-nodes-in-root-to-leaf-paths/README.md): delete nodes by returning
the cleaned subtree.

- 1325 Delete Leaves With a Given Value.
- 814 Binary Tree Pruning.
- 1110 Delete Nodes And Return Forest.

## Edge cases

- The whole tree disappears (empty).
- A node with the value that still has other children (it stays).
- A chain that disappears step by step.

## Related problems

- 814, 1110, 1080.
