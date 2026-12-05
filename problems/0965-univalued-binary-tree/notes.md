## The task

Decide whether every node of a binary tree has the same value.

## Background

**Any traversal, one comparison per node.** "All values are equal" is the same as "every value equals the
root's value": visit all nodes (DFS or BFS, recursive or with an explicit stack) and stop at the first
mismatch.

**Local formulation.** Equivalently, every node equals its children ("each edge joins equal values"), which
gives the recursive one-liner

```text
unival(node) = (no left or left.val == node.val and unival(left)) and (the same for right)
```

**Follow-up: count the univalue subtrees** (250): a post-order computation where each node reports whether
its subtree is univalued; and 687 (longest univalue path).

## Approaches

### 1. Traverse the tree and compare every value with the root's

**Complexity.** O(n) time, O(h) space.

<!-- code: compare_with_root -->

## The general form

*A property that must hold at every node: one traversal with early exit.*

- 965 Univalued Binary Tree.
- 250 Count Univalue Subtrees, 687 Longest Univalue Path.
- 100 Same Tree, 101 Symmetric Tree.
- 98 Validate Binary Search Tree (the condition carries bounds).

## Edge cases

- A single node.
- A mismatch at the root's child or at a deep leaf.

## Related problems

- 250, 687 Longest Univalue Path, 100 Same Tree.
